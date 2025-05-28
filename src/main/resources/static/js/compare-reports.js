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
            <div class="col-md-6">${renderReport(report1)}</div>
            <div class="col-md-6">${renderReport(report2)}</div>
        </div>
    `;
}
function renderReport(report) {
    return `
        <div class="report-section">
            ${renderBikeDetails(report)}
            ${renderTestResults(report)}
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
                <tr><td>Accu Capacity</td><td>${report.accuCapacity}</td></tr>
                <tr><td>Brand</td><td>${report.brand}</td></tr>
                <tr><td>Type</td><td>${report.type}</td></tr>
                <tr><td>Bike Size</td><td>${report.bikeSize}</td></tr>
                <tr><td>Gear Type</td><td>${report.gearType}</td></tr>
                <tr><td>Engine Type</td><td>${report.engineType}</td></tr>
                <tr><td>Powertrain</td><td>${report.powertrain}</td></tr>
                <tr><td>Max Support</td><td>${report.maxSupport}</td></tr>
                <tr><td>Engine Power Max</td><td>${report.enginePowerMax}</td></tr>
                <tr><td>Engine Power Nominal</td><td>${report.enginePowerNominal}</td></tr>
                <tr><td>Engine Torque</td><td>${report.engineTorque}</td></tr>
            </tbody>
            </table>
        </div>
    `;
}

function renderTestResults(report) {
    return `

    <div class="table-container">
            <h3 class="comparison-section-header">Test Results</h3>
            <table class="comparison-table">
            <thead>
                <tr><th colspan="2">Test Results</th></tr>
            </thead>
            <tbody>
                <tr><td>Engine Power Max Measured</td><td>${report.enginePowerMaxMeasured}</td></tr>
                <tr><td>Engine Power Max (%)</td><td>${report.enginePowerMaxPercentage}</td></tr>
                <tr><td>Engine Torque Max Measured</td><td>${report.engineTorqueMaxMeasured}</td></tr>
                <tr><td>Engine Torque Max (%)</td><td>${report.engineTorqueMaxPercentage}</td></tr>
                <tr><td>Max Support Measured</td><td>${report.maxSupportMeasured}</td></tr>
                <tr><td>Max Support (%)</td><td>${report.maxSupportPercentage}</td></tr>
                <tr><td>Max Wheel Power Measured</td><td>${report.maxWheelPowerMeasured}</td></tr>
                <tr><td>Max Wheel Power (%)</td><td>${report.maxWheelPowerPercentage}</td></tr>
                <tr><td>Test Procedures Score</td><td>${report.scoreTestProcedures}</td></tr>
                <tr><td>Continuous Load</td><td>${report.continuousLoad}</td></tr>
                <tr><td>Temperature Rise</td><td>${report.temperatureRise}</td></tr>
                <tr><td>Load Score</td><td>${report.loadScore}</td></tr>
                <tr><td>Available Capacity</td><td>${report.availableCapacity}</td></tr>
                <tr><td>Battery Health</td><td>${report.batteryHealth}</td></tr>
                <tr><td>Battery Score</td><td>${report.batteryScore}</td></tr>
                <tr><td>Axles Condition</td><td>${report.axles}</td></tr>
                <tr><td>Trapsas Condition</td><td>${report.trapsas}</td></tr>
                <tr><td>Bearings Health Score</td><td>${report.bearingsHealthScore}</td></tr>
            </tbody>
            </table>
        </div>

    `;
}