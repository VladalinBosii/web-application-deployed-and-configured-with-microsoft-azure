document.addEventListener('DOMContentLoaded', function () {
    const editButtons = document.querySelectorAll('.edit-test-bench-btn');
    editButtons.forEach(editButton => {
        editButton.addEventListener('click', updateTestBench);
    });

    document.getElementById('createTestBenchBtn').addEventListener('click', createTestBench);
});
async function createTestBench() {
    const version = document.getElementById('createVersion').value;
    const productionDate = document.getElementById('createProductionDate').value;
    const bikeShopId = document.getElementById('createBikeShops').value;
    const bikeShopName = document.getElementById('createBikeShops').options[bikeShopId].text;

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

            // Dynamically add the new test bench to the table
            const tableBody = document.querySelector('table tbody');
            const newRow = document.createElement('tr');
            newRow.id = `test-bench-${createdTestBench.id}`;

            newRow.innerHTML = `
                <td>${tableBody.children.length + 1}</td>
                <td>${createdTestBench.version}</td>
                <td>${createdTestBench.productionDate}</td>
                <td>${bikeShopName}</td>
                <td>
                    <button type="button" class="btn btn-primary btn-sm edit-test-bench-btn">
                        <i class="bi bi-pencil-square"></i>
                    </button>
                </td>
            `;

            tableBody.appendChild(newRow);

            // Add event listener to the new edit button
            newRow.querySelector('.edit-test-bench-btn').addEventListener('click', updateTestBench);

            // Close the modal
            const createModal = bootstrap.Modal.getInstance(document.getElementById('createTestBenchModal'));
            createModal.hide();

            // Clear the form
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

    const bikeShopSelect = document.getElementById('bikeShops');
    const options = Array.from(bikeShopSelect.options);
    const selectedOption = options.find(opt => opt.text === bikeShopName);

    if (selectedOption) {
        bikeShopSelect.value = selectedOption.value;
    } else {
        console.error('Bike shop not found:', bikeShopName);
        bikeShopSelect.value = '';
    }

    // Show the modal
    const editModal = new bootstrap.Modal(document.getElementById('editTestBenchModal'));
    editModal.show();

    // Handle the Update button click
    document.getElementById('updateTestBenchBtn').addEventListener('click', async function () {
        const updatedBikeShopId = document.getElementById('bikeShops').value;

        const updatedTestBench = {
            bikeShopId: updatedBikeShopId
        };

        try {
            const response = await fetch(`/api/test-benches/${testBenchId}`, {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(updatedTestBench)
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

        // Close the modal
        editModal.hide();
    }, { once: true }); // Use { once: true } to prevent multiple listeners
}