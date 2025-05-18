import {token, header} from './util/csrf.js'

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

    const bikeCondition = {
        // Visual inspection components
        tires: document.querySelector('input[name="tires"]:checked')?.value,
        bell: document.querySelector('input[name="bell"]:checked')?.value,
        cranks: document.querySelector('input[name="cranks"]:checked')?.value,
        elWiring: document.querySelector('input[name="elWiring"]:checked')?.value,
        frame: document.querySelector('input[name="frame"]:checked')?.value,
        handles: document.querySelector('input[name="handles"]:checked')?.value,
        chain: document.querySelector('input[name="chain"]:checked')?.value,
        pedals: document.querySelector('input[name="pedals"]:checked')?.value,
        reflectors: document.querySelector('input[name="reflectors"]:checked')?.value,
        breakPads: document.querySelector('input[name="breakPads"]:checked')?.value,
        breakLevers: document.querySelector('input[name="breakLevers"]:checked')?.value,
        breakCables: document.querySelector('input[name="breakCables"]:checked')?.value,
        breakDisks: document.querySelector('input[name="breakDisks"]:checked')?.value,
        gearCables: document.querySelector('input[name="gearCables"]:checked')?.value,
        mudguards: document.querySelector('input[name="mudguards"]:checked')?.value,
        stem: document.querySelector('input[name="stem"]:checked')?.value,
        rearGear: document.querySelector('input[name="rearGear"]:checked')?.value,
        frontGear: document.querySelector('input[name="frontGear"]:checked')?.value,
        rimsAndSpokes: document.querySelector('input[name="rimsAndSpokes"]:checked')?.value,
        rearSuspension: document.querySelector('input[name="rearSuspension"]:checked')?.value,
        frontSuspension: document.querySelector('input[name="frontSuspension"]:checked')?.value,
        saddle: document.querySelector('input[name="saddle"]:checked')?.value,

        // Functional check components
        rearLights: document.querySelector('input[name="rearLights"]:checked')?.value,
        rearBreak: document.querySelector('input[name="rearBreak"]:checked')?.value,
        derailleurGears: document.querySelector('input[name="derailleurGears"]:checked')?.value,
        display: document.querySelector('input[name="display"]:checked')?.value,
        gsmHolder: document.querySelector('input[name="gsmHolder"]:checked')?.value,
        hubGear: document.querySelector('input[name="hubGear"]:checked')?.value,
        headLights: document.querySelector('input[name="headLights"]:checked')?.value,
        frontBreak: document.querySelector('input[name="frontBreak"]:checked')?.value,
        saddleSuspension: document.querySelector('input[name="saddleSuspension"]:checked')?.value,


        comment: document.getElementById("comment").value

    };

    const formData = {
        bikeId: parseInt(document.getElementById("bikeId").value),
        testType: document.getElementById("testType").value,
        testBench: document.getElementById("testBench").value,
        bikeCondition: bikeCondition,
        horizontalRange: parseFloat(document.getElementById("horizontalMin")?.value || 3.0),
        verticalRange: parseFloat(document.getElementById("verticalMin")?.value || 3.0)

    };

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

document.addEventListener('DOMContentLoaded', function() {
    // Handle Visual Inspection toggle
    const visualCollapse = document.getElementById('visualInspection');
    const visualChevron = document.querySelector('[data-bs-target="#visualInspection"] svg');

    visualCollapse.addEventListener('show.bs.collapse', function() {
        visualChevron.classList.replace('bi-chevron-down', 'bi-chevron-up');
    });
    visualCollapse.addEventListener('hide.bs.collapse', function() {
        visualChevron.classList.replace('bi-chevron-up', 'bi-chevron-down');
    });

    // Handle Functional Check toggle
    const functionalCollapse = document.getElementById('functionalCheck');
    const functionalChevron = document.querySelector('[data-bs-target="#functionalCheck"] svg');

    functionalCollapse.addEventListener('show.bs.collapse', function() {
        functionalChevron.classList.replace('bi-chevron-down', 'bi-chevron-up');
    });
    functionalCollapse.addEventListener('hide.bs.collapse', function() {
        functionalChevron.classList.replace('bi-chevron-up', 'bi-chevron-down');
    });
});


