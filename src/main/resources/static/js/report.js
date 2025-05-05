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
        const response = await fetch(`/api/tests/${testId}`);
        if (!response.ok) {
            throw new Error(`Error loading auto-report: ${response.status}`);
        }
        const reportDto = await response.json();
        populateBikeInfo(reportDto);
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

function populateBikeInfo(data) {
    // Basic Bike Info
    document.getElementById('bikeBrand').textContent = data.brand;
    document.getElementById('bikeType').textContent = data.type;
    document.getElementById('chassisNumber').textContent = data.chassisNumber;
    document.getElementById('productionDate').textContent = new Date(data.productionDate).toLocaleDateString();
    document.getElementById('bikeSize').textContent = data.bikeSize;

    // Technical Specifications
    document.getElementById('mileage').textContent = `${data.mileage} `;
    document.getElementById('gearType').textContent = data.gearType;
    document.getElementById('motorType').textContent = data.engineType;
    document.getElementById('powertrain').textContent = data.powertrain;
    document.getElementById('batteryCapacity').textContent = `${data.accuCapacity}`;
    document.getElementById('maxSupport').textContent = `${data.maxSupport}`;

    // Engine Performance
    document.getElementById('enginePowerMax').textContent = `${data.enginePowerMax}`;
    document.getElementById('enginePowerNominal').textContent = `${data.enginePowerNominal}`;
    document.getElementById('engineTorque').textContent = `${data.engineTorque}`;

    populateVisualInspection(data);
    populateOverseeResults(data);
    populateNominalLoad(data);
    populateBatteryHealth(data);
    populateBearingsHealth(data);
    populateFunctionalInspection(data);

}

function populateVisualInspection(data) {
    const parts = [
        { field: 'tires', label: 'Tires' },
        { field: 'bell', label: 'Bell' },
        { field: 'cranks', label: 'Cranks' },
        { field: 'elWiring', label: 'Electrical Wiring' },
        { field: 'frame', label: 'Frame' },
        { field: 'handles', label: 'Handles' },
        { field: 'chain', label: 'Chain' },
        { field: 'pedals', label: 'Pedals' },
        { field: 'reflectors', label: 'Reflectors' },
        { field: 'breakPads', label: 'Brake Pads' },
        { field: 'breakLevers', label: 'Brake Levers' },
        { field: 'breakCables', label: 'Brake Cables' },
        { field: 'breakDisks', label: 'Brake Disks' },
        { field: 'gearCables', label: 'Gear Cables' },
        { field: 'mudguards', label: 'Mudguards' },
        { field: 'stem', label: 'Stem' },
        { field: 'rearGear', label: 'Rear Gear' },
        { field: 'frontGear', label: 'Front Gear' },
        { field: 'rimsAndSpokes', label: 'Rims & Spokes' },
        { field: 'rearSuspension', label: 'Rear Suspension' },
        { field: 'frontSuspension', label: 'Front Suspension' },
        { field: 'saddle', label: 'Saddle' }
    ];

    const tbody = document.getElementById('visualInspectionBody');
    tbody.innerHTML = parts.map(part => {
        const condition = data[part.field];
        return `
        <tr>
            <td>${part.label}</td>
            ${Object.values(VisualCondition).map(vc => `
            <td class="text-center">
                ${condition?.symbol === vc.symbol ?
            '<i class="bi bi-check-square-fill text-primary"></i>' :
            '<i class="bi bi-square text-muted opacity-25"></i>'}
            </td>
            `).join('')}
        </tr>
        `;
    }).join('');

    // Populate comments
    document.getElementById('technicianComments').textContent =
        data.comment || 'No additional comments provided';
}


// Mock enum for JavaScript (should match your Java enum)
const VisualCondition = {
    VERY_BAD: { symbol: '--' },
    BAD: { symbol: '-' },
    NEUTRAL: { symbol: ' ' },
    GOOD: { symbol: '+' },
    VERY_GOOD: { symbol: '++' },
    NOT_APPLICABLE: { symbol: 'n.v.t.' }
};


function populateOverseeResults(data) {
    // Engine Power
    document.getElementById('enginePowerResult').textContent = data.enginePowerMaxMeasured.toFixed(2);
    document.getElementById('enginePowerDeviation').textContent = `${data.enginePowerMaxPercentage.toFixed(1)}%`;

    // Engine Torque
    document.getElementById('engineTorqueResult').textContent = data.engineTorqueMaxMeasured.toFixed(2);
    document.getElementById('engineTorqueDeviation').textContent = `${data.engineTorqueMaxPercentage.toFixed(1)}%`;

    // Max Support
    document.getElementById('maxSupportResult').textContent = data.maxSupportMeasured.toFixed(2);
    document.getElementById('maxSupportDeviation').textContent = `${data.maxSupportPercentage.toFixed(1)}%`;

    // Wheel Power
    document.getElementById('wheelPowerResult').textContent = data.maxWheelPowerMeasured.toFixed(2);
    document.getElementById('wheelPowerDeviation').textContent = `${data.maxWheelPowerPercentage.toFixed(1)}%`;

    // Score
    document.getElementById('overseeScore').textContent = data.scoreTestProcedures;
}


function populateNominalLoad(data) {
    // Continuous Load
    document.getElementById('continuousLoad').textContent =
        data.continuousLoad.toFixed(2);

    // Temperature Rise
    document.getElementById('temperatureRise').textContent =
        data.temperatureRise.toFixed(2);

    // Load Score
    document.getElementById('loadScore').textContent = data.loadScore;
}


function populateBatteryHealth(data) {
    // Available Capacity
    document.getElementById('availableCapacity').textContent =
        data.availableCapacity.toFixed(2);

    // Battery Health
    document.getElementById('batteryHealth').textContent =
        data.batteryHealth.toFixed(1);

    // Battery Score
    document.getElementById('batteryScore').textContent = data.batteryScore;
}

function populateBearingsHealth(data) {
    // Axles Condition
    document.getElementById('axlesCondition').textContent = data.axles;

    // Trapsas Condition
    document.getElementById('trapsasCondition').textContent = data.trapsas;

    // Bearings Health Score
    document.getElementById('bearingsHealthScore').textContent = data.bearingsHealthScore;
}


function populateFunctionalInspection(data) {
    const components = [
        { field: 'rearLights', label: 'Rear Lights' },
        { field: 'rearBreak', label: 'Rear Brake' },
        { field: 'derailleurGears', label: 'Derailleur Gears' },
        { field: 'display', label: 'Display' },
        { field: 'gsmHolder', label: 'GSM Holder' },
        { field: 'hubGear', label: 'Hub Gear' },
        { field: 'headLights', label: 'Head Lights' },
        { field: 'frontBreak', label: 'Front Brake' },
        { field: 'saddleSuspension', label: 'Saddle Suspension' }
    ];

    const tbody = document.getElementById('functionalInspectionBody');
    tbody.innerHTML = components.map(comp => {
        const condition = data[comp.field];
        return `
        <tr>
            <td>${comp.label}</td>
            ${['+', '-', 'n.v.t.'].map(symbol => `
            <td class="text-center">
                ${condition?.symbol === symbol ?
            '<i class="bi bi-check-square-fill text-primary"></i>' :
            '<i class="bi bi-square text-muted opacity-25"></i>'}
            </td>
            `).join('')}
        </tr>
        `;
    }).join('');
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
