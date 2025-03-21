const urlParams = new URLSearchParams(window.location.search);
const bikeId = urlParams.get('bikeId');

// Redirect back if no bike selected
if (!bikeId) {
    alert("No bike selected. Please choose a bike first.");
    window.location.href = "/bike-choice";
}

document.getElementById("bikeId").value = bikeId;

// Load bike details for user display
async function loadBikeInfo() {
    const response = await fetch(`/api/bikes/${bikeId}`);
    if (response.ok) {
        const bike = await response.json();
        document.getElementById("bikeInfo").innerHTML = `
            <h5>${bike.brand} ${bike.type}</h5>
            <p><strong>Owner:</strong> ${bike.ownerFirstName} ${bike.ownerLastName}</p>
            <p><strong>Chassis:</strong> ${bike.chassisNumber}</p>
        `;
    } else {
        document.getElementById("bikeInfo").textContent = "Failed to load bike info.";
    }
}

loadBikeInfo();

document.getElementById('testForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const startButton = e.target.querySelector('button[type="submit"]');
    startButton.disabled = true;
    startButton.innerHTML = 'Starting Test <span class="spinner-border spinner-border-sm"></span>';

    const formData = {
        bikeId: parseInt(document.getElementById("bikeId").value),
        testType: document.getElementById("testType").value,
        testBench: document.getElementById("testBench").value
    };

    try {
        const response = await fetch('/api/tests', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(formData)
        });

        if (!response.ok) {
            throw new Error(`HTTP error! Status: ${response.status}`);
        }

        const testResponse = await response.json();

        if (!testResponse || !testResponse.id) {
            throw new Error("Invalid response from server: Missing 'id'");
        }

        const testId = testResponse.id;
        startPolling(testId);

    } catch (error) {
        showError(error.message);
    } finally {
        startButton.disabled = false;
        startButton.innerHTML = 'Start Test';
    }
});

async function startPolling(testId) {
    console.log("Polling test ID:", testId);

    if (!testId || typeof testId !== "string") {
        showError("Invalid Test ID! Cannot poll status.");
        return;
    }

    const startTime = Date.now();
    updateStatus(0, 'STARTED');

    const timerInterval = setInterval(async () => {
        try {
            const response = await fetch(`/api/tests/${testId}`);
            if (!response.ok) {
                throw new Error(`Failed to fetch test status: ${response.status}`);
            }
            const status = await response.json();
            console.log("Test Status Response:", status);
            const elapsed = Math.floor((Date.now() - startTime) / 1000);
            updateStatus(elapsed, status.state);

            if (status.state === 'COMPLETED') {
                clearInterval(timerInterval);
                console.log("Test completed! Downloading report...");
                downloadReport(testId);
                // Show the "Visualize Test Report" button
                showVisualizeButton();
            }
        } catch (error) {
            clearInterval(timerInterval);
            showError(error.message);
        }
    }, 3000);
}

async function downloadReport(testId) {
    try {
        const response = await fetch(`/api/tests/${testId}/report`);
        if (!response.ok) {
            throw new Error('Failed to download report');
        }
        const blob = await response.blob();
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = 'report.csv';
        document.body.appendChild(a);
        a.click();
        window.URL.revokeObjectURL(url);
    } catch (error) {
        showError(error.message);
    }
}

function updateStatus(seconds, state) {
    document.getElementById('status').textContent =
        `Test running for ${seconds} seconds - Status: ${state}`;
}

function showError(error) {
    document.getElementById('status').textContent = `Error: ${error}`;
}


function showVisualizeButton() {
    let container = document.getElementById('visualizeReportContainer');
    if (!container) {
        container = document.createElement('div');
        container.id = 'visualizeReportContainer';
        container.classList.add('text-center', 'mt-3');
        document.body.appendChild(container);
    }
    container.innerHTML = `
        <button class="btn btn-secondary" onclick="window.location.href='/report'">
            Visualize Test Report
        </button>
    `;
}

