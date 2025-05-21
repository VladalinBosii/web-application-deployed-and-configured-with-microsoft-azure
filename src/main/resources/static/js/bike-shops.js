let token = '';
let header = '';

document.addEventListener('DOMContentLoaded', () => {
    token = document.querySelector('meta[name="_csrf"]')?.content || '';
    header = document.querySelector('meta[name="_csrf_header"]')?.content || '';
});

const bikeShopBody = document.getElementById('bike-shop-body');

async function fetchBikeShops() {
    try {
        const response = await fetch("/api/bike-shops", {
            headers: {
                "Accept": "application/json"
            }
        });

        if (response.status === 200) {
            const bikeShops = await response.json();
            bikeShopBody.innerHTML = '';

            bikeShops.forEach((bikeShop, index) => {
                const row = document.createElement('tr');
                row.id = `bike-shop-${bikeShop.id}`;
                row.className = 'clickable-row';  // Add clickable class
                row.innerHTML = `
                    <td>${index + 1}</td>
                    <td>${bikeShop.name}</td>
                    <td>${bikeShop.city}</td>
                    <td>${bikeShop.country}</td>
                    <td></td> <!-- Empty cell for alignment -->
                `;
                bikeShopBody.appendChild(row);
            });

            attachEventListeners();
        } else {
            console.error("Failed to fetch bike shops", response.statusText);
        }
    } catch (error) {
        console.error("Error fetching bike shops:", error);
    }
}

function attachEventListeners() {
    // Handle row clicks for showing edit modal
    bikeShopBody.addEventListener('click', (event) => {
        const row = event.target.closest('tr.clickable-row');
        if (row) {
            showEditModal(row);
        }
    });

    document.getElementById('createBikeShopBtn').addEventListener('click', createBikeShop);
}

function showEditModal(row) {
    const bikeShopId = parseInt(row.id.replace('bike-shop-', ''));

    // Populate modal with current values
    document.getElementById('editName').value = row.querySelector('td:nth-child(2)').textContent;
    document.getElementById('editCity').value = row.querySelector('td:nth-child(3)').textContent;
    document.getElementById('editCountry').value = row.querySelector('td:nth-child(4)').textContent;

    const editModal = new bootstrap.Modal(document.getElementById('editBikeShopModal'));
    editModal.show();

    document.getElementById('updateBikeShopBtn').onclick = async function() {
        const updatedBikeShop = {
            name: document.getElementById('editName').value,
            city: document.getElementById('editCity').value,
            country: document.getElementById('editCountry').value
        };

        try {
            const response = await fetch(`/api/bike-shops/${bikeShopId}`, {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json',
                    [header]: token
                },
                body: JSON.stringify(updatedBikeShop)
            });

            if (response.ok) {
                // Update the row with new values
                row.querySelector('td:nth-child(2)').textContent = updatedBikeShop.name;
                row.querySelector('td:nth-child(3)').textContent = updatedBikeShop.city;
                row.querySelector('td:nth-child(4)').textContent = updatedBikeShop.country;
                alert('Bike shop updated successfully!');
            } else {
                const error = await response.json();
                alert(`Error: ${error.message}`);
            }
        } catch (error) {
            console.error('Error updating bike shop:', error);
            alert('An error occurred while updating the bike shop');
        }
        editModal.hide();
    };
}

async function createBikeShop() {
    const newBikeShop = {
        name: document.getElementById('createName').value,
        city: document.getElementById('createCity').value,
        country: document.getElementById('createCountry').value
    };

    try {
        const response = await fetch('/api/bike-shops', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                [header]: token
            },
            body: JSON.stringify(newBikeShop)
        });

        if (response.ok) {
            const createdBikeShop = await response.json();

            const newRow = document.createElement('tr');
            newRow.id = `bike-shop-${createdBikeShop.id}`;
            newRow.className = 'clickable-row';
            newRow.innerHTML = `
                <td>${bikeShopBody.children.length + 1}</td>
                <td>${createdBikeShop.name}</td>
                <td>${createdBikeShop.city}</td>
                <td>${createdBikeShop.country}</td>
                <td></td>
            `;

            bikeShopBody.appendChild(newRow);

            const createModal = bootstrap.Modal.getInstance(document.getElementById('createBikeShopModal'));
            createModal.hide();
            document.getElementById('createBikeShopForm').reset();
            alert('Bike shop created successfully!');
        } else {
            const error = await response.json();
            alert(`Error: ${error.message}`);
        }
    } catch (error) {
        console.error('Error creating bike shop:', error);
        alert('An error occurred while creating the bike shop');
    }
}

// Initial fetch
fetchBikeShops();