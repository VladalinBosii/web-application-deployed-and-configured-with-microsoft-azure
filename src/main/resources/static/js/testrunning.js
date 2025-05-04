import {token, header} from './util/csrf.js'

const urlParams = new URLSearchParams(window.location.search);
const bikeId = urlParams.get('bikeId');
const bikeCondition = JSON.parse(localStorage.getItem('bikeCondition'));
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

// Load available test benches
async function loadTestBenches() {
    try {
        const response = await fetch("/api/test-benches", {
            headers: {
                "Accept": "application/json"
            }
        });

        if (response.ok) {
            const testBenches = await response.json();
            const testBenchSelect = document.getElementById("testBench");

            // Clear existing options
            testBenchSelect.innerHTML = '';

            // Add default option
            const defaultOption = document.createElement('option');
            defaultOption.value = '';
            defaultOption.textContent = 'Select a test bench';
            defaultOption.disabled = true;
            defaultOption.selected = true;
            testBenchSelect.appendChild(defaultOption);

            // Add fetched test benches
            testBenches.forEach(testBench => {
                const option = document.createElement('option');
                option.value = testBench.id;
                option.textContent = `Bench ${testBench.id}`;
                testBenchSelect.appendChild(option);
            });
        } else {
            console.error("Failed to fetch test benches", response.statusText);
            // Fallback to default options if fetch fails
            const testBenchSelect = document.getElementById("testBench");
            testBenchSelect.innerHTML = `
                <option value="1">Default bench 1</option>
                <option value="2">Default bench 2</option>
            `;
        }
    } catch (error) {
        console.error("Error fetching test benches:", error);
        // Fallback to default options if error occurs
        const testBenchSelect = document.getElementById("testBench");
        testBenchSelect.innerHTML = `
            <option value="1">Bench 1</option>
            <option value="2">Bench 2</option>
        `;
    }
}

// Initialize the page
async function initPage() {
    await loadBikeInfo();
    await loadTestBenches();
}

initPage();

document.getElementById('testForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const startButton = e.target.querySelector('button[type="submit"]');
    startButton.disabled = true;
    startButton.innerHTML = 'Starting Test <span class="spinner-border spinner-border-sm"></span>';

    const formData = {
        bikeId: parseInt(document.getElementById("bikeId").value),
        testType: document.getElementById("testType").value,
        testBench: document.getElementById("testBench").value,
        bikeCondition: bikeCondition
    };
    console.log("Bike condition from localStorage:", JSON.parse(localStorage.getItem("bikeCondition")));

    try {
        const response = await fetch('/api/tests-api', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' , [header]: token},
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
            const response = await fetch(`/api/tests-api/${testId}`);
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
                showVisualizeButton(testId);
                localStorage.removeItem("bikeCondition");
            }
        } catch (error) {
            clearInterval(timerInterval);
            showError(error.message);
        }
    }, 3000);
}

async function downloadReport(testId) {
    try {
        const save = await fetch(`/api/tests-api/${testId}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' , [header]: token}
        });
        const response = await fetch(`/api/csvs/${testId}`);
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


function showVisualizeButton(testId) {
    let container = document.getElementById('visualizeReportContainer');
    if (!container) {
        container = document.createElement('div');
        container.id = 'visualizeReportContainer';
        container.classList.add('text-center', 'mt-3');
        // document.body.appendChild(container);
        document.getElementById('buttons').appendChild(container)
    }

    container.innerHTML = `
        <!-- Manual CSV approach -->
        <button class="btn btn-secondary me-2" onclick="window.location.href='/report'">
            Visualize Test Report (Manual CSV Upload)
        </button>
        <!--  auto approach -->
        <button class="btn btn-primary-custom btn-lg text-white" onclick="window.location.href='/report?testId=${testId}'">
            Automatically Generate Report
        </button>
    `;
}


