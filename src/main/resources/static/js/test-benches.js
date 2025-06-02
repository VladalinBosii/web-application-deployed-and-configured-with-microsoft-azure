import {header, token} from './util/csrf.js'

const testBenchBody = document.getElementById('test-bench-body');
const testBenchForm = document.getElementById('createTestBenchModal');

async function fetchTestBenches() {
    try {
        const response = await fetch("/api/test-benches", {
            headers: {
                "Accept": "application/json"
            }
        });

        if (response.status === 200) {
            const testBenches = await response.json();
            testBenchBody.innerHTML = '';

            testBenches.forEach((testBench, index) => {
                const row = document.createElement('tr');
                row.id = `test-bench-${testBench.id}`;
                row.className = 'clickable-row';
                row.innerHTML = `
                    <td>${index + 1}</td>
                    <td>${testBench.version}</td>
                    <td>${testBench.productionDate}</td>
                    <td>${testBench.bikeShopName}</td>
                    <td></td> <!-- Empty cell for alignment -->
                `;
                testBenchBody.appendChild(row);
            });

        } else {
            console.error("Failed to fetch test benches", response.statusText);
        }
    } catch (error) {
        console.error("Error fetching test benches:", error);
    }
}

function attachEventListeners() {
    // Handle row clicks for showing edit modal
    testBenchBody.addEventListener('click', (event) => {
        const row = event.target.closest('tr.clickable-row');
        if (row) {
            showEditModal(row);
        }
    });

    document.getElementById('createTestBenchBtn').addEventListener('click', createTestBench);
}

function showValidationErrors(errors) {
    // Clear previous errors
    testBenchForm.querySelectorAll('.is-invalid').forEach(el => el.classList.remove('is-invalid'));
    testBenchForm.querySelectorAll('.invalid-feedback').forEach(el => el.remove());

    Object.entries(errors).forEach(([field, message]) => {
        const input = document.getElementById(field);
        if (input) {
            input.classList.add('is-invalid');
            const errorDiv = document.createElement('div');
            errorDiv.className = 'invalid-feedback';
            errorDiv.textContent = message;
            input.parentNode.appendChild(errorDiv);
        }
    });
}

function showEditModal(row) {
    const testBenchId = parseInt(row.id.replace('test-bench-', ''));
    const bikeShopName = row.querySelector('td:nth-child(4)').textContent;

    const bikeShopSelect = document.getElementById('editBikeShop');
    const options = Array.from(bikeShopSelect.options);
    const selectedOption = options.find(opt => opt.text === bikeShopName);

    if (selectedOption) {
        bikeShopSelect.value = selectedOption.value;
    } else {
        console.error('Bike shop not found:', bikeShopName);
        bikeShopSelect.value = '';
    }

    const editModal = new bootstrap.Modal(document.getElementById('editTestBenchModal'));
    editModal.show();

    // Update the event listener for the save button
    document.getElementById('updateTestBenchBtn').onclick = async function() {
        const updatedBikeShopId = document.getElementById('editBikeShop').value;

        try {
            const response = await fetch(`/api/test-benches/${testBenchId}`, {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json',
                    [header]: token
                },
                body: JSON.stringify({ bikeShopId: updatedBikeShopId })
            });

            if (response.ok) {
                row.querySelector('td:nth-child(4)').textContent = bikeShopSelect.options[bikeShopSelect.selectedIndex].text;
                Swal.fire({
                    icon: 'success',
                    title: 'Successful',
                    text: 'Test bench successfully updated.'
                });
                editModal.hide();
            } else if (response.status === 400) {
                const errors = await response.json();
                showValidationErrors(errors);
            } else {
                const error = await response.json();
                Swal.fire({
                    icon: 'error',
                    title: 'Error',
                    text: 'Could not perform this action.'
                });
                console.log(`Error: ${error.message}`);
            }
        } catch (error) {
            console.error('Error updating test bench:', error);
            Swal.fire({
                icon: 'error',
                title: 'Network Error',
                text: 'Sorry! An error occurred while performing this action.'
            });
        }
    };
}

async function createTestBench() {
    const version = document.getElementById('createVersion').value;
    const productionDate = document.getElementById('createProductionDate').value;
    const bikeShopId = document.getElementById('createBikeShop').value;
    const bikeShopSelect = document.getElementById('createBikeShop');
    const bikeShopName = bikeShopSelect.options[bikeShopSelect.selectedIndex].text;
    console.log(bikeShopName);
    console.log(bikeShopId);

    const newTestBench = {
        bikeShopId: bikeShopId,
        productionDate: productionDate,
        version: version
    };

    try {
        const response = await fetch('/api/test-benches', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                [header]: token
            },
            body: JSON.stringify(newTestBench)
        });

        if (response.ok) {
            const createdTestBench = await response.json();

            const newRow = document.createElement('tr');
            newRow.id = `test-bench-${createdTestBench.id}`;
            newRow.className = 'clickable-row';
            newRow.innerHTML = `
                <td>${testBenchBody.children.length + 1}</td>
                <td>${createdTestBench.version}</td>
                <td>${createdTestBench.productionDate}</td>
                <td>${bikeShopName}</td>
                <td></td>
            `;

            testBenchBody.appendChild(newRow);

            const createModal = bootstrap.Modal.getInstance(document.getElementById('createTestBenchModal'));
            createModal.hide();
            document.getElementById('createTestBenchForm').reset();
            Swal.fire({
                icon: 'success',
                title: 'Successful',
                text: 'Test bench successfully created.'
            });

        } else if (response.status === 400) {
            const errors = await response.json();
            showValidationErrors(errors);
        }
        else {
            Swal.fire({
                icon: 'error',
                title: 'Error',
                text: 'Could not perform this action.'
            });

            const error = await response.json();
            console.error(`Error: ${error.message}`);
        }
    } catch (error) {
        console.error('Error creating test bench:', error);
        Swal.fire({
            icon: 'error',
            title: 'Network Error',
            text: 'Sorry! An error occurred while performing this action.'
        });
    }
}

// Initial fetch
fetchTestBenches();
attachEventListeners();