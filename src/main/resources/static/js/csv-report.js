document.addEventListener('DOMContentLoaded', function() {
    // Get the form and add submit event listener
    const reportForm = document.getElementById('reportForm');
    reportForm.addEventListener('submit', function(e) {
        e.preventDefault();
        processCsv();
    });

    // Fetch bike models and populate the dropdown
    fetchBikeModels();

    // Add change event listener to the bike model dropdown
    const bikeModelSelect = document.getElementById('bikeModel');
    bikeModelSelect.addEventListener('change', function() {
        const selectedBikeId = this.value;
        if (selectedBikeId) {
            displayBikeDetails(selectedBikeId);
        } else {
            // Hide bike details if no bike is selected
            document.getElementById('bikeDetails').classList.add('d-none');
        }
    });

    // Function to process the CSV file
    function processCsv() {
        const fileInput = document.getElementById('file');
        const file = fileInput.files[0];
        if (!file) {
            alert('Please select a CSV file first.');
            return;
        }

        const reader = new FileReader();
        reader.onload = function(e) {
            const csvData = e.target.result;
            const results = parseCSV(csvData);
            if (results.length > 0) {
                calculateAndDisplayMetrics(results);
            } else {
                alert('No valid data found in the CSV file.');
            }
        };
        reader.readAsText(file);
    }

    // Function to parse CSV data
    function parseCSV(csvData) {
        const lines = csvData.split('\n');
        const headers = lines[0].split(',');
        const results = [];

        for (let i = 1; i < lines.length; i++) {
            if (!lines[i].trim()) continue;

            const values = lines[i].split(',');
            if (values.length < headers.length) continue;

            const result = {};
            for (let j = 0; j < headers.length; j++) {
                const header = headers[j].trim();
                const value = values[j].trim();

                // Convert values to appropriate types
                if (header === 'timestamp') {
                    result[header] = new Date(value);
                } else if (header === 'chargeStatus' || header === 'statusPlug') {
                    result[header] = value.toLowerCase() === 'true';
                } else if (header === 'assistanceLevel' || header === 'cadanceRpm' || header === 'engineRpm' || header === 'loadPower') {
                    result[header] = parseInt(value);
                } else {
                    result[header] = parseFloat(value);
                }
            }
            results.push(result);
        }

        return results;
    }

    // Function to fetch bikes from the API
    function fetchBikeModels() {
        fetch('/api/bikes')
            .then(response => {
                if (!response.ok) {
                    throw new Error(`Error fetching bikes: ${response.status}`);
                }
                return response.json();
            })
            .then(bikes => {
                populateBikeModelDropdown(bikes);
            })
            .catch(error => {
                console.error('Error fetching bikes:', error);
                alert('Failed to load bikes. Please try again later.');
            });
    }

    // Function to populate the bike dropdown
    function populateBikeModelDropdown(bikes) {
        const bikeModelSelect = document.getElementById('bikeModel');

        // Clear existing options except the first one
        while (bikeModelSelect.options.length > 1) {
            bikeModelSelect.remove(1);
        }

        // Add bikes to the dropdown
        bikes.forEach(bike => {
            const option = document.createElement('option');
            option.value = bike.id;
            option.textContent = `${bike.brand} ${bike.type} - ${bike.chassisNumber}`;
            option.dataset.bike = JSON.stringify(bike); // Store the entire bike object as data attribute
            bikeModelSelect.appendChild(option);
        });
    }

    // Function to display bike details
    function displayBikeDetails(bikeId) {
        const bikeModelSelect = document.getElementById('bikeModel');
        const selectedOption = bikeModelSelect.querySelector(`option[value="${bikeId}"]`);

        if (selectedOption) {
            const bike = JSON.parse(selectedOption.dataset.bike);

            // Populate bike details
            document.getElementById('bikeBrand').textContent = bike.brand;
            document.getElementById('bikeType').textContent = bike.type;
            document.getElementById('bikeSize').textContent = bike.bikeSize;
            document.getElementById('gearType').textContent = bike.gearType;
            document.getElementById('engineType').textContent = bike.engineType;
            document.getElementById('maxSupport').textContent = bike.maxSupport;
            document.getElementById('enginePowerMax').textContent = bike.enginePowerMax;
            document.getElementById('enginePowerNominal').textContent = bike.enginePowerNominal;
            document.getElementById('engineTorque').textContent = bike.engineTorque;

            // Add bike-specific information
            const bikeInfoDiv = document.getElementById('bikeInfo');
            if (bikeInfoDiv) {
                bikeInfoDiv.innerHTML = `
                    <p><strong>Chassis Number:</strong> ${bike.chassisNumber}</p>
                    <p><strong>Production Date:</strong> ${new Date(bike.productionDate).toLocaleDateString()}</p>
                    <p><strong>Mileage:</strong> ${bike.mileage}</p>
                    <p><strong>Battery Capacity:</strong> ${bike.accuCapacity} Wh</p>
                    <p><strong>Owner:</strong> ${bike.ownerFirstName} ${bike.ownerLastName}</p>
                `;
            }

            // Show bike details
            document.getElementById('bikeDetails').classList.remove('d-none');
        }
    }

    // Function to calculate and display metrics
    function calculateAndDisplayMetrics(results) {
        // Get the selected bike
        const bikeSelect = document.getElementById('bikeModel');
        const selectedOption = bikeSelect.options[bikeSelect.selectedIndex];

        if (!selectedOption || !selectedOption.value) {
            alert('Please select a bike first.');
            return;
        }

        const bike = JSON.parse(selectedOption.dataset.bike);

        // Calculate metrics using the bike's model values
        const metrics = calculateMetrics(results, bike);

        // Display metrics in the tables
        displayMetrics(metrics);
    }

    // Function to calculate metrics from test results
    function calculateMetrics(results, bikeModel) {
        // Engine Power Max
        const enginePowerMax = Math.max(...results.map(r => r.enginePowerWatt));
        const enginePowerMaxDeviation = Math.abs((enginePowerMax - bikeModel.enginePowerMax) / bikeModel.enginePowerMax) * 100;

        // Engine Torque Max
        const engineTorqueMax = Math.max(...results.map(r => r.rollTorque));
        const engineTorqueMaxDeviation = Math.abs((engineTorqueMax - bikeModel.engineTorque) / bikeModel.engineTorque) * 100;

        // Max Support
        const maxSupport = bikeModel.maxSupport - (bikeModel.maxSupport / enginePowerMax);
        const maxSupportDeviation = Math.abs((maxSupport - bikeModel.maxSupport) / bikeModel.maxSupport) * 100;

        // Wheel Power Max
        const wheelPowerMax = Math.max(...results.map(r => r.wheelPowerWatt));
        const wheelPowerMaxDeviation = Math.abs((wheelPowerMax - bikeModel.enginePowerMax) / bikeModel.enginePowerMax) * 100;

        // Oversee Score
        const overseeScore = Math.round(100 - ((enginePowerMaxDeviation + engineTorqueMaxDeviation + maxSupportDeviation + wheelPowerMaxDeviation) / 4));

        // Continuous Load
        const continuousLoad = enginePowerMax;

        // Temperature Rise
        const maxTemp = Math.max(...results.map(r => r.batteryTemperatureCelsius));
        const minTemp = Math.min(...results.map(r => r.batteryTemperatureCelsius));
        const temperatureRise = maxTemp - minTemp;

        // Load Score (placeholder)
        const loadScore = 75; // Placeholder value

        // Available Capacity
        let availableCapacity = 0;
        const sortedResults = [...results].sort((a, b) => a.timestamp - b.timestamp);

        for (let i = 1; i < sortedResults.length; i++) {
            const prev = sortedResults[i - 1];
            const curr = sortedResults[i];

            const avgPower = (prev.batteryVoltage * prev.batteryCurrent + curr.batteryVoltage * curr.batteryCurrent) / 2.0;
            const durationHours = (curr.timestamp - prev.timestamp) / 3600000.0; // Convert ms to hours
            availableCapacity += avgPower * durationHours;
        }

        // Battery Health (placeholder)
        const batteryHealth = 85; // Placeholder value

        // Battery Score (placeholder)
        const batteryScore = Math.round(batteryHealth);

        // Axles Condition
        const maxHorizontalInclination = Math.max(...results.map(r => r.horizontalInclination));
        const minHorizontalInclination = Math.min(...results.map(r => r.horizontalInclination));
        const horizontalRange = 20; // Placeholder value
        const axlesCondition = (maxHorizontalInclination - minHorizontalInclination) > horizontalRange ? "Bad" : "Good";

        // Trapsas Condition
        const maxVerticalInclination = Math.max(...results.map(r => r.verticalInclination));
        const minVerticalInclination = Math.min(...results.map(r => r.verticalInclination));
        const verticalRange = 15; // Placeholder value
        const trapsasCondition = (maxVerticalInclination - minVerticalInclination) > verticalRange ? "Bad" : "Good";

        // Bearings Health Score (placeholder)
        const bearingsHealthScore = axlesCondition === "Good" && trapsasCondition === "Good" ? 90 : 50;

        return {
            enginePowerMax,
            enginePowerMaxDeviation,
            engineTorqueMax,
            engineTorqueMaxDeviation,
            maxSupport,
            maxSupportDeviation,
            wheelPowerMax,
            wheelPowerMaxDeviation,
            overseeScore,
            continuousLoad,
            temperatureRise,
            loadScore,
            availableCapacity,
            batteryHealth,
            batteryScore,
            axlesCondition,
            trapsasCondition,
            bearingsHealthScore
        };
    }

    // Function to display metrics in the tables
    function displayMetrics(metrics) {
        // Get the container for the report visualization
        const reportVisualization = document.getElementById('reportVisualization');
        reportVisualization.innerHTML = ''; // Clear previous content

        // Create container for all tables
        const tablesContainer = document.createElement('div');
        tablesContainer.className = 'tables-container';

        // Create and append Oversee Test Results table
        tablesContainer.appendChild(createOverseeTestResultsTable(metrics));

        // Create and append Nominal Load Results table
        tablesContainer.appendChild(createNominalLoadResultsTable(metrics));

        // Create and append Battery Health Analysis table
        tablesContainer.appendChild(createBatteryHealthTable(metrics));

        // Create and append Bearings Health Assessment table
        tablesContainer.appendChild(createBearingsHealthTable(metrics));

        // Append all tables to the report visualization container
        reportVisualization.appendChild(tablesContainer);
    }

    // Function to create Oversee Test Results table
    function createOverseeTestResultsTable(metrics) {
        const container = document.createElement('div');
        container.className = 'mt-4';

        const heading = document.createElement('h5');
        heading.className = 'mb-3';
        heading.textContent = 'Oversee Test Results';
        container.appendChild(heading);

        const tableResponsive = document.createElement('div');
        tableResponsive.className = 'table-responsive';

        const table = document.createElement('table');
        table.className = 'table table-bordered table-sm';

        // Create table header
        const thead = document.createElement('thead');
        thead.className = 'table-light';
        const headerRow = document.createElement('tr');

        const headers = ['', 'Result', 'Deviation', 'Unit'];
        headers.forEach(headerText => {
            const th = document.createElement('th');
            th.textContent = headerText;
            headerRow.appendChild(th);
        });

        thead.appendChild(headerRow);
        table.appendChild(thead);

        // Create table body
        const tbody = document.createElement('tbody');

        // Engine Power row
        const enginePowerRow = document.createElement('tr');
        enginePowerRow.innerHTML = `
            <td>Engine Power (max)</td>
            <td>${metrics.enginePowerMax.toFixed(2)}</td>
            <td>${metrics.enginePowerMaxDeviation.toFixed(2)}%</td>
            <td>W</td>
        `;
        tbody.appendChild(enginePowerRow);

        // Engine Torque row
        const engineTorqueRow = document.createElement('tr');
        engineTorqueRow.innerHTML = `
            <td>Engine Torque (max)</td>
            <td>${metrics.engineTorqueMax.toFixed(2)}</td>
            <td>${metrics.engineTorqueMaxDeviation.toFixed(2)}%</td>
            <td>Nm</td>
        `;
        tbody.appendChild(engineTorqueRow);

        // Max Support row
        const maxSupportRow = document.createElement('tr');
        maxSupportRow.innerHTML = `
            <td>Max Support</td>
            <td>${metrics.maxSupport.toFixed(2)}</td>
            <td>${metrics.maxSupportDeviation.toFixed(2)}%</td>
            <td>N</td>
        `;
        tbody.appendChild(maxSupportRow);

        // Wheel Power row
        const wheelPowerRow = document.createElement('tr');
        wheelPowerRow.innerHTML = `
            <td>Wheel Power (max)</td>
            <td>${metrics.wheelPowerMax.toFixed(2)}</td>
            <td>${metrics.wheelPowerMaxDeviation.toFixed(2)}%</td>
            <td>W</td>
        `;
        tbody.appendChild(wheelPowerRow);

        // Oversee Score row
        const overseeScoreRow = document.createElement('tr');
        overseeScoreRow.className = 'table-active';
        overseeScoreRow.innerHTML = `
            <td colspan="1"><strong>Score</strong></td>
            <td class="fw-bold">${metrics.overseeScore}</td>
            <td></td>
            <td>0-100</td>
        `;
        tbody.appendChild(overseeScoreRow);

        table.appendChild(tbody);
        tableResponsive.appendChild(table);
        container.appendChild(tableResponsive);

        return container;
    }

    // Function to create Nominal Load Results table
    function createNominalLoadResultsTable(metrics) {
        const container = document.createElement('div');
        container.className = 'mt-4';

        const heading = document.createElement('h5');
        heading.className = 'mb-3';
        heading.textContent = 'Nominal Load Results';
        container.appendChild(heading);

        const tableResponsive = document.createElement('div');
        tableResponsive.className = 'table-responsive';

        const table = document.createElement('table');
        table.className = 'table table-bordered table-sm';

        // Create table header
        const thead = document.createElement('thead');
        thead.className = 'table-light';
        const headerRow = document.createElement('tr');

        const headers = ['', 'Value', 'Unit'];
        headers.forEach(headerText => {
            const th = document.createElement('th');
            th.textContent = headerText;
            headerRow.appendChild(th);
        });

        thead.appendChild(headerRow);
        table.appendChild(thead);

        // Create table body
        const tbody = document.createElement('tbody');

        // Continuous Load row
        const continuousLoadRow = document.createElement('tr');
        continuousLoadRow.innerHTML = `
            <td>Continuous Load</td>
            <td>${metrics.continuousLoad.toFixed(2)}</td>
            <td>W</td>
        `;
        tbody.appendChild(continuousLoadRow);

        // Temperature Rise row
        const temperatureRiseRow = document.createElement('tr');
        temperatureRiseRow.innerHTML = `
            <td>Temperature Rise</td>
            <td>${metrics.temperatureRise.toFixed(2)}</td>
            <td>°C</td>
        `;
        tbody.appendChild(temperatureRiseRow);

        // Load Score row
        const loadScoreRow = document.createElement('tr');
        loadScoreRow.className = 'table-active';
        loadScoreRow.innerHTML = `
            <td><strong>Load Score</strong></td>
            <td class="fw-bold">${metrics.loadScore}</td>
            <td>0-100</td>
        `;
        tbody.appendChild(loadScoreRow);

        table.appendChild(tbody);
        tableResponsive.appendChild(table);
        container.appendChild(tableResponsive);

        return container;
    }

    // Function to create Battery Health Analysis table
    function createBatteryHealthTable(metrics) {
        const container = document.createElement('div');
        container.className = 'mt-4';

        const heading = document.createElement('h5');
        heading.className = 'mb-3';
        heading.textContent = 'Battery Health Analysis';
        container.appendChild(heading);

        const tableResponsive = document.createElement('div');
        tableResponsive.className = 'table-responsive';

        const table = document.createElement('table');
        table.className = 'table table-bordered table-sm';

        // Create table header
        const thead = document.createElement('thead');
        thead.className = 'table-light';
        const headerRow = document.createElement('tr');

        const headers = ['', 'Value', 'Unit'];
        headers.forEach(headerText => {
            const th = document.createElement('th');
            th.textContent = headerText;
            headerRow.appendChild(th);
        });

        thead.appendChild(headerRow);
        table.appendChild(thead);

        // Create table body
        const tbody = document.createElement('tbody');

        // Available Capacity row
        const availableCapacityRow = document.createElement('tr');
        availableCapacityRow.innerHTML = `
            <td>Available Capacity</td>
            <td>${metrics.availableCapacity.toFixed(2)}</td>
            <td>Wh</td>
        `;
        tbody.appendChild(availableCapacityRow);

        // Battery Health row
        const batteryHealthRow = document.createElement('tr');
        batteryHealthRow.innerHTML = `
            <td>Battery Health</td>
            <td>${metrics.batteryHealth.toFixed(2)}%</td>
            <td>%</td>
        `;
        tbody.appendChild(batteryHealthRow);

        // Battery Score row
        const batteryScoreRow = document.createElement('tr');
        batteryScoreRow.className = 'table-active';
        batteryScoreRow.innerHTML = `
            <td><strong>Battery Score</strong></td>
            <td class="fw-bold">${metrics.batteryScore}</td>
            <td>0-100</td>
        `;
        tbody.appendChild(batteryScoreRow);

        table.appendChild(tbody);
        tableResponsive.appendChild(table);
        container.appendChild(tableResponsive);

        return container;
    }

    // Function to create Bearings Health Assessment table
    function createBearingsHealthTable(metrics) {
        const container = document.createElement('div');
        container.className = 'mt-4';

        const heading = document.createElement('h5');
        heading.className = 'mb-3';
        heading.textContent = 'Bearings Health Assessment';
        container.appendChild(heading);

        const tableResponsive = document.createElement('div');
        tableResponsive.className = 'table-responsive';

        const table = document.createElement('table');
        table.className = 'table table-bordered table-sm';

        // Create table header
        const thead = document.createElement('thead');
        thead.className = 'table-light';
        const headerRow = document.createElement('tr');

        const headers = ['', 'Condition', 'Unit'];
        headers.forEach(headerText => {
            const th = document.createElement('th');
            th.textContent = headerText;
            headerRow.appendChild(th);
        });

        thead.appendChild(headerRow);
        table.appendChild(thead);

        // Create table body
        const tbody = document.createElement('tbody');

        // Axles row
        const axlesRow = document.createElement('tr');
        axlesRow.innerHTML = `
            <td>Axles</td>
            <td>${metrics.axlesCondition}</td>
            <td>N/A</td>
        `;
        tbody.appendChild(axlesRow);

        // Trapsas row
        const trapsasRow = document.createElement('tr');
        trapsasRow.innerHTML = `
            <td>Trapsas</td>
            <td>${metrics.trapsasCondition}</td>
            <td>N/A</td>
        `;
        tbody.appendChild(trapsasRow);

        // Bearings Health Score row
        const bearingsHealthScoreRow = document.createElement('tr');
        bearingsHealthScoreRow.className = 'table-active';
        bearingsHealthScoreRow.innerHTML = `
            <td><strong>Bearings Health Score</strong></td>
            <td class="fw-bold">${metrics.bearingsHealthScore}</td>
            <td>0-100</td>
        `;
        tbody.appendChild(bearingsHealthScoreRow);

        table.appendChild(tbody);
        tableResponsive.appendChild(table);
        container.appendChild(tableResponsive);

        return container;
    }
});
