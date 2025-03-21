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

                row.innerHTML = `
                    <td>${index + 1}</td>
                    <td>${bikeShop.name}</td>
                    <td>${bikeShop.city}</td>
                    <td>${bikeShop.country}</td>
                    <td>
                        <button type="button" class="btn btn-primary btn-sm edit-bike-shop-btn">
                            <i class="bi bi-pencil-square"></i>
                        </button>
                    </td>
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
    const editButtons = document.querySelectorAll('.edit-bike-shop-btn');
    editButtons.forEach(button => {
        button.addEventListener('click', updateBikeShop);
    });

    document.getElementById('createBikeShopBtn').addEventListener('click', createBikeShop);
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
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(newBikeShop)
        });

        if (response.ok) {
            const createdBikeShop = await response.json();

            const newRow = document.createElement('tr');
            newRow.id = `bike-shop-${createdBikeShop.id}`;

            newRow.innerHTML = `
                <td>${bikeShopBody.children.length + 1}</td>
                <td>${createdBikeShop.name}</td>
                <td>${createdBikeShop.city}</td>
                <td>${createdBikeShop.country}</td>
                <td>
                    <button type="button" class="btn btn-primary btn-sm edit-bike-shop-btn">
                        <i class="bi bi-pencil-square"></i>
                    </button>
                    <button type="button" class="btn btn-danger btn-sm delete-bike-shop-btn">
                        <i class="bi bi-trash-fill"></i>
                    </button>
                </td>
            `;

            bikeShopBody.appendChild(newRow);
            newRow.querySelector('.edit-bike-shop-btn').addEventListener('click', updateBikeShop);
            newRow.querySelector('.delete-bike-shop-btn').addEventListener('click', deleteBikeShop);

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

async function updateBikeShop(event) {
    const button = event.target.closest('button');
    const row = button.closest('tr');
    const bikeShopId = parseInt(row.id.replace('bike-shop-', ''));

    // Populate modal with current values
    document.getElementById('editName').value = row.querySelector('td:nth-child(2)').textContent;
    document.getElementById('editCity').value = row.querySelector('td:nth-child(3)').textContent;
    document.getElementById('editCountry').value = row.querySelector('td:nth-child(4)').textContent;

    const editModal = new bootstrap.Modal(document.getElementById('editBikeShopModal'));
    editModal.show();

    document.getElementById('updateBikeShopBtn').addEventListener('click', async function () {
        const updatedBikeShop = {
            name: document.getElementById('editName').value,
            city: document.getElementById('editCity').value,
            country: document.getElementById('editCountry').value
        };

        try {
            const response = await fetch(`/api/bike-shops/${bikeShopId}`, {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(updatedBikeShop)
            });

            if (response.ok) {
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
    }, { once: true });
}

// Initial fetch
fetchBikeShops();