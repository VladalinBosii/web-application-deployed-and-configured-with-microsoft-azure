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

                row.innerHTML = `
                    <td>${index + 1}</td>
                    <td>${testBench.version}</td>
                    <td>${testBench.productionDate}</td>
                    <td>${testBench.bikeShopName}</td>
                    <td>
                        <button type="button" class="btn btn-primary btn-sm edit-test-bench-btn">
                            <i class="bi bi-pencil-square"></i>
                        </button>
                    </td>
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
    const editButtons = document.querySelectorAll('.edit-test-bench-btn');
    editButtons.forEach(editButton => {
        editButton.addEventListener('click', updateTestBench);
    });

    document.getElementById('createTestBenchBtn').addEventListener('click', createTestBench);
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
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(newTestBench)
        });

        if (response.ok) {
            const createdTestBench = await response.json();

            const newRow = document.createElement('tr');
            newRow.id = `test-bench-${createdTestBench.id}`;

            newRow.innerHTML = `
                <td>${testBenchBody.children.length + 1}</td>
                <td>${createdTestBench.version}</td>
                <td>${createdTestBench.productionDate}</td>
                <td>${bikeShopName}</td>
                <td>
                    <button type="button" class="btn btn-primary btn-sm edit-test-bench-btn">
                        <i class="bi bi-pencil-square"></i>
                    </button>
                </td>
            `;

            testBenchBody.appendChild(newRow);
            newRow.querySelector('.edit-test-bench-btn').addEventListener('click', updateTestBench);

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

async function updateTestBench(event) {
    const button = event.target.closest('button');
    const row = button.closest('tr');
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

    document.getElementById('updateTestBenchBtn').addEventListener('click', async function () {
        const updatedBikeShopId = document.getElementById('editBikeShop').value;

        try {
            const response = await fetch(`/api/test-benches/${testBenchId}`, {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json'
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
    }, { once: true });
}

// Initial fetch
fetchTestBenches();