document.addEventListener("DOMContentLoaded", async () => {
    //  Extract testId from the query string
    const urlParams = new URLSearchParams(window.location.search);
    const testId = urlParams.get("testId");

    if (!testId) {
        alert("No testId provided!");
        return;
    }

    try {
        //  Fetch the DB-based ReportDto for this testId
        const response = await fetch(`/api/reports?testId=${testId}`);
        if (!response.ok) {
            throw new Error(`Error loading auto-report: ${response.status}`);
        }
        const reportDto = await response.json();
        displayAutoReport(reportDto);
    } catch (err) {
        console.error(err);
        alert("Failed to load auto-generated report. Check console.");
    }
});

function displayAutoReport(reportDto) {
    const container = document.getElementById("autoReportVisualization");
    const summary = reportDto.generalInfo;
    const measurements = reportDto.measurements;
    if (!summary || !measurements) {
        container.innerHTML = `<p>Incomplete data returned from server.</p>`;
        return;
    }
    container.innerHTML = `
        <div class="mt-4">
          <h5>Auto-Generated Report (DB-based)</h5>
          <p><strong>Bike Health Score:</strong> 
             <span id="bikeHealthScore">${Number(summary.bikeHealthScore ?? 0).toFixed(0)}</span>%</p>
          <p><strong>Battery Health Score:</strong> 
             <span id="batteryHealthScore">${Number(summary.batteryHealthScore ?? 0).toFixed(0)}</span>%</p>
          <hr>
          <h5>Average Measurements</h5>
          <p>Avg Battery Voltage: <span id="avgBatteryVoltage">${Number(summary.avgBatteryVoltage ?? 0).toFixed(2)}</span> V</p>
          <p>Avg Battery Current: <span id="avgBatteryCurrent">${Number(summary.avgBatteryCurrent ?? 0).toFixed(2)}</span> A</p>
          <p>Avg Battery Temperature: <span id="avgBatteryTemperature">${Number(summary.avgBatteryTemperature ?? 0).toFixed(2)}</span> °C</p>
          <p>Avg Engine Power: <span id="avgEnginePower">${Number(summary.avgEnginePower ?? 0).toFixed(2)}</span> W</p>
        </div>

        <!-- Gauges -->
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
    createSegmentedGaugeChart("batteryGauge", summary.batteryHealthScore, "Battery Health");
    createSegmentedGaugeChart("bikeGauge", summary.bikeHealthScore, "Bike Health");
    createRidePerformanceBarChart("rideBarChart", {
        avgBikeWheelSpeed: summary.avgBikeWheelSpeed ?? 0,
        avgWheelPower: summary.avgWheelPower ?? 0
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
            ctx.fillText(gaugeValue.toFixed(0), centerX, centerY);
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
    document
        .getElementById('generateQr')
        .addEventListener('click', () => {
            const current = encodeURIComponent(window.location.href);
            window.open(`/print-qrcode?url=${current}`, '_blank');
        });
}
