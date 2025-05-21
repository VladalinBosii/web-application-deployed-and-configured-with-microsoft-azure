let token = '';
let header = '';

document.addEventListener('DOMContentLoaded', () => {
    token = document.querySelector('meta[name="_csrf"]')?.content || '';
    header = document.querySelector('meta[name="_csrf_header"]')?.content || '';
});

const testBenchBody = document.getElementById('test-bench-body');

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

            attachEventListeners();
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
                const selectedBikeShop = bikeShopSelect.options[bikeShopSelect.selectedIndex].text;
                row.querySelector('td:nth-child(4)').textContent = selectedBikeShop;
                alert('Test bench updated successfully!');
            } else {
                const error = await response.json();
                alert(`Error: ${error.message}`);
            }
        } catch (error) {
            console.error('Error updating test bench:', error);
            alert('An error occurred while updating the test bench');
        }
        editModal.hide();
    };
}

async function createTestBench() {
    const version = document.getElementById('createVersion').value;
    const productionDate = document.getElementById('createProductionDate').value;
    const bikeShopId = document.getElementById('createBikeShop').value;
    const bikeShopName = document.getElementById('createBikeShop').options[bikeShopId].text;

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
            alert('Test bench created successfully!');
        } else {
            const error = await response.json();
            alert(`Error: ${error.message}`);
        }
    } catch (error) {
        console.error('Error creating test bench:', error);
        alert('An error occurred while creating the test bench');
    }
}

// Initial fetch
fetchTestBenches();