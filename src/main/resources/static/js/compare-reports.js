document.addEventListener('DOMContentLoaded', async () => {
    try {
        const reportIdMap = {};
        const response = await fetch('/api/tests/all');
        if (!response.ok) throw new Error('Failed to fetch reports');
        const reports = await response.json();

        // Create datalist options
        const datalist = document.getElementById('reportOptions');
        reports.forEach(report => {
            const option = document.createElement('option');
            const optionValue=`${report.bikeModel} - ${report.customerName} - ${report.savedAt.replace('T',' ').substring(0,19)}`;
            option.value = optionValue;
            reportIdMap[optionValue] = report.testId;
            datalist.appendChild(option);
        });

        // Add input validation
        const inputs = document.querySelectorAll('input[list="reportOptions"]');
        inputs.forEach(input => {
            input.addEventListener('change', () => {
                const selectedValue = input.value;
                const selectedId = reportIdMap[selectedValue];

                if (!selectedId) {
                    input.setCustomValidity('Please select a valid report from the list');
                    delete input.dataset.selectedId;
                } else {
                    input.setCustomValidity('');
                    input.dataset.selectedId = selectedId;
                }
            });
        });

        // Update form submission to use the actual IDs
        document.getElementById('compareForm').addEventListener('submit',  async (e)  => {
            e.preventDefault();
            const report1Id = document.getElementById('report1').dataset.selectedId;
            const report2Id = document.getElementById('report2').dataset.selectedId;


            if (!report1Id || !report2Id) {
                alert('Please select two valid reports to compare');
                return;
            }

            if (report1Id && report2Id) {
                const [report1, report2] = await Promise.all([
                    fetchReport(report1Id),
                    fetchReport(report2Id)
                ]);
                renderReports(report1, report2);
            }
        });




    } catch (error) {
        console.error('Error:', error);
        alert('Failed to load reports. Please try again later.');
    }
});

async function fetchReport(id) {
    const response = await fetch(`/api/tests/${id}`);
    if (!response.ok) throw new Error('Failed to fetch report');
    return await response.json();
}

function renderReports(report1, report2) {
    const container = document.getElementById('comparisonResults');
    container.innerHTML = `
        <div class="row">
            <div class="col-md-6">${renderReport(report1, report2)}</div>
            <div class="col-md-6">${renderReport(report2, report1)}</div>
        </div>
    `;
}
function renderReport(report, comparisonReport) {
    return `
        <div class="report-section">
            ${renderBikeDetails(report)}
            ${renderTestResults(report, comparisonReport)}
        </div>
    `;
}

function renderBikeDetails(report) {
    return `

 <div class="table-container">
            <h3 class="comparison-section-header">Bike & Model Details</h3>
            <table class="comparison-table">
            <thead>
                <tr><th colspan="2">Bike & Model Details</th></tr>
            </thead>
            <tbody>
                <tr><td>Chassis Number</td><td>${report.chassisNumber}</td></tr>
                <tr><td>Production Date</td><td>${report.productionDate}</td></tr>
                <tr><td>Mileage</td><td>${report.mileage}</td></tr>
                <tr><td>Accu Capacity</td><td>${report.accuCapacity} Wh</td></tr>
                <tr><td>Brand</td><td>${report.brand}</td></tr>
                <tr><td>Type</td><td>${report.type}</td></tr>
                <tr><td>Bike Size</td><td>${report.bikeSize}</td></tr>
                <tr><td>Gear Type</td><td>${report.gearType}</td></tr>
                <tr><td>Engine Type</td><td>${report.engineType}</td></tr>
                <tr><td>Powertrain</td><td>${report.powertrain}</td></tr>
                <tr><td>Max Support</td><td>${report.maxSupport} %</td></tr>
                <tr><td>Engine Power Max</td><td>${report.enginePowerMax} W</td></tr>
                <tr><td>Engine Power Nominal</td><td>${report.enginePowerNominal} W</td></tr>
                <tr><td>Engine Torque</td><td>${report.engineTorque} Nm</td></tr>
            </tbody>
            </table>
        </div>
    `;
}

function renderTestResults(report, compareTo) {
    return `
    <div class="table-container">
        <h3 class="comparison-section-header">Test Results</h3>
        <table class="comparison-table">
        <thead>
            <tr><th>Metric</th><th>Value</th><th></th></tr>
        </thead>
        <tbody>
            ${renderComparisonRow('Engine Power Max Measured', report.enginePowerMaxMeasured, compareTo.enginePowerMaxMeasured, 'W')}
            ${renderComparisonRow('Engine Power Max (%)', report.enginePowerMaxPercentage, compareTo.enginePowerMaxPercentage, '%')}
            ${renderComparisonRow('Engine Torque Max Measured', report.engineTorqueMaxMeasured, compareTo.engineTorqueMaxMeasured, 'Nm')}
            ${renderComparisonRow('Engine Torque Max (%)', report.engineTorqueMaxPercentage, compareTo.engineTorqueMaxPercentage, '%')}
            ${renderComparisonRow('Max Support Measured', report.maxSupportMeasured, compareTo.maxSupportMeasured, 'N')}
            ${renderComparisonRow('Max Support (%)', report.maxSupportPercentage, compareTo.maxSupportPercentage, '%')}
            ${renderComparisonRow('Max Wheel Power Measured', report.maxWheelPowerMeasured, compareTo.maxWheelPowerMeasured, 'W')}
            ${renderComparisonRow('Max Wheel Power (%)', report.maxWheelPowerPercentage, compareTo.maxWheelPowerPercentage, '%')}
            ${renderComparisonRow('Test Procedures Score', report.scoreTestProcedures, compareTo.scoreTestProcedures)}
            ${renderComparisonRow('Continuous Load', report.continuousLoad, compareTo.continuousLoad, 'W')}
            ${renderComparisonRow('Temperature Rise', report.temperatureRise, compareTo.temperatureRise, '°C')}
            ${renderComparisonRow('Load Score', report.loadScore, compareTo.loadScore)}
            ${renderComparisonRow('Available Capacity', report.availableCapacity, compareTo.availableCapacity, 'Wh')}
            ${renderComparisonRow('Battery Health', report.batteryHealth, compareTo.batteryHealth, '%')}
            ${renderComparisonRow('Battery Score', report.batteryScore, compareTo.batteryScore)}
            ${renderComparisonRow('Axles Condition', report.axles, compareTo.axles)}
            ${renderComparisonRow('Trapsas Condition', report.trapsas, compareTo.trapsas)}
            ${renderComparisonRow('Bearings Health Score', report.bearingsHealthScore, compareTo.bearingsHealthScore)}
        </tbody>
        </table>
    </div>
    `;
}
function renderComparisonRow(label, value, compareValue, unit = '') {
    const formattedValue = `${formatNumber(value)} ${unit}`.trim();
    const arrow = getComparisonArrow(value, compareValue);
    return `<tr><td>${label}</td><td>${formattedValue}</td><td>${arrow}</td></tr>`;
}


function formatNumber(value) {
    const num = parseFloat(value);
    return isNaN(num) ? value : num.toFixed(2);
}

function getComparisonArrow(current, other) {
    const curr = parseFloat(current);
    const comp = parseFloat(other);
    if (isNaN(curr) || isNaN(comp)) return '–';
    if (curr > comp) return '<span style="color:green">↑</span>';
    if (curr < comp) return '<span style="color:red">↓</span>';
    return '–';
}