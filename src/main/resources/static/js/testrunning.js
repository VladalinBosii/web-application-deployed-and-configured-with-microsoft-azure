document.getElementById('testForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const startButton = e.target.querySelector('button[type="submit"]');
    startButton.disabled = true;
    startButton.innerHTML = 'Starting Test <span class="spinner-border spinner-border-sm"></span>';

    const formData = {
        type: e.target.type.value,
        batteryCapacity: parseInt(e.target.batteryCapacity.value),
        maxSupport: parseInt(e.target.maxSupport.value),
        enginePowerMax: parseInt(e.target.enginePowerMax.value),
        enginePowerNominal: parseInt(e.target.enginePowerNominal.value),
        engineTorque: parseInt(e.target.engineTorque.value)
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
        console.log("Received Test Response:", testResponse); // Debugging step

        if (!testResponse || !testResponse.id) {
            throw new Error("Invalid response from server: Missing 'id'");
        }


        const testId = testResponse.id;
        console.log("Extracted Test ID:", testId); // Debugging step

        startPolling(testResponse.id);

    } catch (error) {
        showError(error.message);
    } finally {
        startButton.disabled = false;
        startButton.innerHTML = 'Start Test';
    }
});

async function startPolling(testId) {
    console.log("Polling test ID:", testId); // Debugging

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
            console.log("Test Status Response:", status); // Debugging step

            const elapsed = Math.floor((Date.now() - startTime) / 1000);
            updateStatus(elapsed, status.state);

            if (status.state === 'COMPLETED') {
                clearInterval(timerInterval);
                console.log("Test completed! Downloading report...");
                downloadReport(testId);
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

