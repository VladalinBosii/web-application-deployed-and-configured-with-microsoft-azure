let token = '';
let header = '';

document.addEventListener('DOMContentLoaded', () => {
    token = document.querySelector('meta[name="_csrf"]')?.content || '';
    header = document.querySelector('meta[name="_csrf_header"]')?.content || '';
});


const reportForm = document.getElementById("reportForm");
    reportForm.addEventListener("submit", async (e) => {
        e.preventDefault();
        const fileInput = document.getElementById("file");
        if (!fileInput.files[0]) {
            alert("Please select a file first!");
            return;
        }

        const formData = new FormData(reportForm);

        try {
            const uploadResponse = await fetch("/api/csv-reports", {
                method: "POST",
                headers: {
                    [header]:token
                },
                body: formData
            });

            if (!uploadResponse.ok) {
                throw new Error(`Upload failed with status ${uploadResponse.status}`);
            }

            const summaryResponse = await fetch("/api/csv-reports");
            if (!summaryResponse.ok) {
                throw new Error("Failed to fetch report summary.");
            }
            const summary = await summaryResponse.json();

            displayReport(summary);
        } catch (error) {
            alert("An error occurred. See console for details.");
        }
});
function displayReport(data) {
    const container = document.getElementById("reportVisualization");
    container.innerHTML = `
        <div class="mt-4">
          <h5>Report Metrics</h5>
          <p>Bike Health Score: <span id="bikeHealthScore">${Number(data.bikeHealthScore ?? 0).toFixed(0)}</span>%</p>
          <p>Battery Health Score: <span id="batteryHealthScore">${Number(data.batteryHealthScore ?? 0).toFixed(0)}</span>%</p>
          <hr>
          <h5>Average Measurements</h5>
          <p>Average Battery Voltage: <span id="avgBatteryVoltage">${Number(data.avgBatteryVoltage ?? 0).toFixed(2)}</span> V</p>
          <p>Average Battery Current: <span id="avgBatteryCurrent">${Number(data.avgBatteryCurrent ?? 0).toFixed(2)}</span> A</p>
          <p>Average Battery Temperature: <span id="avgBatteryTemperature">${Number(data.avgBatteryTemperature ?? 0).toFixed(2)}</span> °C</p>
          <p>Average Engine Power: <span id="avgEnginePower">${Number(data.avgEnginePower ?? 0).toFixed(2)}</span> W</p>
        </div>
        <div class="row mt-4">
          <div class="col-md-6 text-center">
            <canvas id="batteryGauge"></canvas>
          </div>
          <div class="col-md-6 text-center">
            <canvas id="bikeGauge"></canvas>
          </div>
        </div>
        <div class="row mt-4">
          <div class="col-12 text-center">
            <canvas id="rideBarChart"></canvas>
          </div>
        </div>
    `;
    createSegmentedGaugeChart("batteryGauge", data.batteryHealthScore, "Battery Health");
    createSegmentedGaugeChart("bikeGauge", data.bikeHealthScore, "Bike Health");

    createRidePerformanceBarChart("rideBarChart", {
        avgBikeWheelSpeed: data.avgBikeWheelSpeed ?? 0,
        avgWheelPower: data.avgWheelPower ?? 0
    });
}
function createSegmentedGaugeChart(canvasId, value, chartTitle) {
    const ctx = document.getElementById(canvasId).getContext("2d");
    const totalSegments = 10;
    const dataValues = new Array(totalSegments).fill(1);
    const filledSegments = Math.floor((value / 100) * totalSegments);

    const colorSteps = [
        "#ff5c66", "#ff7466", "#ff8c66", "#ffa266", "#ffb566",
        "#ffc966", "#ffdb66", "#cccd66", "#9acd66", "#66cc66"
    ];
    const backgroundColors = colorSteps.map((color, i) =>
        i < filledSegments ? color : "#eaeaea"
    );

    const config = {
        type: "doughnut",
        data: {
            labels: new Array(totalSegments).fill(""),
            datasets: [{
                data: dataValues,
                backgroundColor: backgroundColors
            }]
        },
        options: {
            rotation: 270,
            circumference: 180,
            cutout: "60%",
            plugins: {
                legend: { display: false },
                tooltip: { enabled: false },
                title: { display: true, text: chartTitle }
            },
            events: []
        },
        plugins: [centerTextPlugin(value)]
    };

    new Chart(ctx, config);
}
function centerTextPlugin(gaugeValue) {
    const valueToDisplay = typeof gaugeValue !== "undefined" ? gaugeValue : 0;
    return {
        id: "centerTextPlugin",
        afterDraw(chart) {
            const { ctx, chartArea } = chart;
            const centerX = (chartArea.left + chartArea.right) / 2;
            const centerY = (chartArea.top + chartArea.bottom) / 2;
            ctx.save();
            ctx.fillStyle = "#333";
            ctx.font = "bold 40px sans-serif";
            ctx.textAlign = "center";
            ctx.textBaseline = "middle";
            ctx.fillText(valueToDisplay.toFixed(0), centerX, centerY);
            ctx.restore();
        }
    };
}
function createRidePerformanceBarChart(canvasId, summary) {
    const ctx = document.getElementById(canvasId).getContext("2d");
    const labels = ["Wheel Speed (km/h)", "Wheel Power (W)"];
    const values = [summary.avgBikeWheelSpeed, summary.avgWheelPower];

    new Chart(ctx, {
        type: "bar",
        data: {
            labels,
            datasets: [{
                label: "Ride Performance",
                data: values,
                backgroundColor: ["#00008B", "#2E8B57"]
            }]
        },
        options: {
            scales: {
                y: {
                    beginAtZero: true,
                    title: { display: true, text: "Value" }
                }
            },
            plugins: {
                legend: { display: false },
                title: {
                    display: true,
                    text: "Ride Performance"
                }
            }
        }
    });
}
