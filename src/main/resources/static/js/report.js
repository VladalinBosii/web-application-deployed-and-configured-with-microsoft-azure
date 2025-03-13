
document.addEventListener('DOMContentLoaded', () => {
    document.getElementById('uploadBtn').addEventListener('click', uploadFile);
    document.getElementById('seeReportBtn').addEventListener('click', seeReport);
});

async function uploadFile() {
    const fileInput = document.getElementById('excelFile');
    if (!fileInput.files[0]) {
        alert('Please select a file first!');
        return;
    }
    const formData = new FormData();
    formData.append('file', fileInput.files[0]);

    try {
        const response = await fetch('/api/reports', {
            method: 'POST',
            headers: { "Accept": "application/json" },
            body: formData
        });
        if (response.status === 201) {
            alert('File uploaded and parsed successfully.');
        } else {
            alert('Upload failed.');
        }
    } catch (error) {
        console.error('Error uploading file:', error);
        alert('An error occurred while uploading the file.');
    }
}
async function seeReport() {
    try {
        const response = await fetch('/api/reports/current', {
            headers: { "Accept": "application/json" }
        });
        if (!response.ok) {
            alert('Could not load report data.');
            return;
        }
        const data = await response.json();
        console.log('Report summary data:', data);
        displayReport(data);
    } catch (error) {
        console.error('Error fetching report data:', error);
        alert('An error occurred while fetching the report data.');
    }
}
function displayReport(data) {
    const genInfo = data.generalInfo;
    document.getElementById('generalInfo').innerHTML = `
    <p><strong>Workshop:</strong> ${genInfo.workshopName}</p>
    <p><strong>Workshop Location:</strong> ${genInfo.workshopLocation}</p>
    <p><strong>Testbench #:</strong> ${genInfo.testbenchNumber}</p>
    <p><strong>Name Mechanic:</strong> ${genInfo.technicianName}</p>
    <p><strong>Review Date:</strong> ${genInfo.reviewDate}</p>
    <p><strong>Bike Owner:</strong> ${genInfo.bikeOwner}</p>
    <p><strong>Bike Brand:</strong> ${genInfo.bikeBrand}</p>
    <p><strong>Bike Type:</strong> ${genInfo.bikeType}</p>
    <p><strong>Chassis Number:</strong> ${genInfo.chassisNumber}</p>
    <p><strong>Gear Type:</strong> ${genInfo.gearType}</p>
    <p><strong>Engine Type:</strong> ${genInfo.engineType}</p>
    <p><strong>Production Date:</strong> ${genInfo.productionDate}</p>
    <p><strong>Engine Torque (Nm):</strong> ${genInfo.engineTorque}</p>
    <p><strong>Mileage (km):</strong> ${genInfo.mileage}</p>
    <p><strong>Accu Capacity (Wh):</strong> ${genInfo.accuCapacity}</p>
    <p><strong>Engine Power (Nominal W):</strong> ${genInfo.enginePowerNominal}</p>
    <p><strong>Max Support (%):</strong> ${genInfo.maxSupport}</p>
  `;

    document.getElementById('avgBatteryVoltage').textContent   = Number(data.avgBatteryVoltage).toFixed(2);
    document.getElementById('avgBatteryCurrent').textContent   = Number(data.avgBatteryCurrent).toFixed(2);
    document.getElementById('avgBatteryTemperature').textContent = Number(data.avgBatteryTemperature).toFixed(2);
    document.getElementById('avgEnginePower').textContent      = Number(data.avgEnginePower).toFixed(2);
    document.getElementById('bikeHealthScore').textContent     = Number(data.bikeHealthScore).toFixed(0);
    document.getElementById('batteryHealthScore').textContent  = Number(data.batteryHealthScore).toFixed(0);
    document.getElementById('batteryHealthStatus').textContent = data.batteryHealthStatus;
    createSegmentedGaugeChart('batteryGauge', data.batteryHealthScore, 'Battery Health');
    createSegmentedGaugeChart('bikeGauge', data.bikeHealthScore, 'Bike Health');
    createRidePerformanceBarChart('rideBarChart', data);
}

function createSegmentedGaugeChart(canvasId, value, chartTitle) {
    const ctx = document.getElementById(canvasId).getContext('2d');
    const totalSegments = 10;
    const dataValues = new Array(totalSegments).fill(1);
    const filledSegments = Math.floor((value / 100) * totalSegments);

    const colorSteps = [
        '#ff5c66', '#ff7466', '#ff8c66', '#ffa266', '#ffb566',
        '#ffc966', '#ffdb66', '#cccd66', '#9acd66', '#66cc66'
    ];
    const backgroundColors = colorSteps.map((color, i) =>
        (i < filledSegments ? color : '#eaeaea')
    );

    const config = {
        type: 'doughnut',
        data: {
            labels: new Array(totalSegments).fill(''),
            datasets: [{
                data: dataValues,
                backgroundColor: backgroundColors
            }]
        },
        options: {
            rotation: 270,
            circumference: 180,
            cutout: '60%',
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
        id: 'centerTextPlugin',
        afterDraw(chart) {
            const { ctx, chartArea } = chart;
            const centerX = (chartArea.left + chartArea.right) / 2;
            const centerY = (chartArea.top + chartArea.bottom) / 2;
            ctx.save();
            ctx.fillStyle = '#333';
            ctx.font = 'bold 40px sans-serif';
            ctx.textAlign = 'center';
            ctx.textBaseline = 'middle';
            ctx.fillText(gaugeValue.toFixed(0), centerX, centerY);
            ctx.restore();
        }
    };
}

function createRidePerformanceBarChart(canvasId, summary) {
    const ctx = document.getElementById(canvasId).getContext('2d');
    const labels = ["Wheel Speed (km/h)", "Wheel Power (W)"];
    const values = [summary.avgBikeWheelSpeed, summary.avgWheelPower];

    new Chart(ctx, {
        type: 'bar',
        data: {
            labels,
            datasets: [{
                label: 'Ride Performance',
                data: values,
                backgroundColor: ['#00008B', '#2E8B57']
            }]
        },
        options: {
            scales: {
                y: {
                    beginAtZero: true,
                    title: { display: true, text: 'Value' }
                }
            },
            plugins: {
                legend: { display: false },
                title: {
                    display: true,
                    text: 'Ride Performance'
                }
            }
        }
    });
}




