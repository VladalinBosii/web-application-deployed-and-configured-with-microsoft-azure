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
    document
        .getElementById('generateQr')
        .addEventListener('click', () => {
            const current = encodeURIComponent(window.location.href);
            window.open(`/print-qrcode?url=${current}`, '_blank');
        });

    document
        .getElementById('downloadPdf')
        .addEventListener('click', () => downloadPDF(testId));

});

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



document
    .getElementById('generateQr')
    .addEventListener('click', () => {
        const current = encodeURIComponent(window.location.href);
        window.open(`/print-qrcode?url=${current}`, '_blank');
    });

function downloadPDF(id) {
    const pdfContainer = document.getElementById("pdf-content");
    const opt = {
        margin:       0.3,
        filename:     'test-report-' + id + '.pdf',
        image:        { type: 'jpeg', quality: 0.98 },
        html2canvas:  {
            scale:       2,
            scrollY:     0,
            useCORS:     true,
            ignoreElements: el => el.classList.contains('no-print')
        },
        jsPDF:        { unit: 'in', format: 'a4', orientation: 'portrait' },
        pagebreak:    { mode: ['avoid-all', 'css' ], before: ['.force-page-break'] },


    }
    return     html2pdf().set(opt).from(pdfContainer).save();
}


