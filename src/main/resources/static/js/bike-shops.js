import {token, header} from './util/csrf.js'

const bikeShopBody = document.getElementById('bike-shop-body');
const countryInput = document.getElementById('countryFilter');
const cityInput = document.getElementById('cityFilter');
const form = document.getElementById('createBikeShopForm');
let allBikeShops = [];

// Debounce function to limit API calls during typing
function debounce(func, timeout = 500) {
    let timer;
    return (...args) => {
        clearTimeout(timer);
        timer = setTimeout(() => { func.apply(this, args); }, timeout);
    };
}

async function fetchBikeShops() {
    try {
        const response = await fetch("/api/bike-shops", {
            headers: { "Accept": "application/json" }
        });

        if(!response.ok) throw new Error('Failed to fetch bikeShop data');
        if(response.status === 200){
            allBikeShops = await response.json();
            renderBikeShops(allBikeShops);
        }
    } catch (error) {
        console.error("Error fetching bike shops:", error);
        showError("Error loading bike shops. Please try again later.");
    }
}

async function fetchFilteredBikeShops(searchValue) {
    try {
        const response = await fetch(`/api/bike-shops/search?value=${encodeURIComponent(searchValue)}`, {
            headers: { "Accept": "application/json" }
        });

        if(!response.ok) throw new Error('Failed to fetch filtered bikeShop data');

        if (response.status === 204) {
            renderBikeShops([]); // No content
        } else {
            const filteredShops = await response.json();
            renderBikeShops(filteredShops);
        }

    } catch (error) {
        console.error("Error fetching filtered bike shops:", error);
        showError("Error applying filters. Please try again.");
    }
}

function renderBikeShops(bikeShops) {
    bikeShopBody.innerHTML = '';

    if (bikeShops.length === 0) {
        bikeShopBody.innerHTML = `
            <tr>
                <td colspan="5" class="text-center py-4 text-muted">
                    No bike shops found matching your criteria
                </td>
            </tr>
        `;
        return;
    }

    bikeShops.forEach((bikeShop, index) => {
        const row = document.createElement('tr');
        row.id = `bike-shop-${bikeShop.id}`;

        // Only make row clickable if modifiable is true
        if (bikeShop.modifiable) {
            row.className = 'clickable-row';
        }

        row.innerHTML = `
            <td>${index + 1}</td>
            <td>${bikeShop.name}</td>
            <td>${bikeShop.city}</td>
            <td>${bikeShop.country}</td>
            <td>
                ${!bikeShop.modifiable && bikeShop.linked ?
            `<button class="btn btn-sm btn-outline-danger unlink-btn" data-bikeshop-id="${bikeShop.id}">
                        <i class="bi bi-link-45deg"></i> Unlink
                    </button>` : ''}
                ${!bikeShop.modifiable && !bikeShop.linked ?
            `<button class="btn btn-sm btn-outline-success link-btn" data-bikeshop-id="${bikeShop.id}">
                        <i class="bi bi-link-45deg"></i> Link
                    </button>` : ''}
            </td>
        `;
        bikeShopBody.appendChild(row);
    });
}

function applyFilters() {
    const country = countryInput.value.trim();
    const city = cityInput.value.trim();

    // If both filters are empty, show all shops
    if (!country && !city) {
        renderBikeShops(allBikeShops);
        return;
    }

    // Use city if provided, otherwise use country
    const searchValue = city || country;
    fetchFilteredBikeShops(searchValue);
}

function attachEventListeners() {
    if (bikeShopBody.dataset.listenerAttached) return;

    bikeShopBody.addEventListener('click', (event) => {
        const linkBtn = event.target.closest('.link-btn');
        const unlinkBtn = event.target.closest('.unlink-btn');
        const row = event.target.closest('tr.clickable-row');

        if (linkBtn) {
            event.stopPropagation(); // Prevent triggering row click
            const bikeShopId = linkBtn.getAttribute('data-bikeshop-id');
            updateBikeOwnerLink(bikeShopId, true);
            return;
        }

        if (unlinkBtn) {
            event.stopPropagation(); // Prevent triggering row click
            const bikeShopId = unlinkBtn.getAttribute('data-bikeshop-id');
            updateBikeOwnerLink(bikeShopId, false);
            return;
        }

        if (row) {
            showEditModal(row);
        }
    });

    document.getElementById('createBikeShopBtn').addEventListener('click', createBikeShop);
    bikeShopBody.dataset.listenerAttached = 'true'; // Mark as initialized
}


async function updateBikeOwnerLink(bikeShopId, addBikeShop) {
    try {
        const response = await fetch('/api/bikeOwners', {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json',
                [header]: token
            },
            body: JSON.stringify({
                bikeShopId: parseInt(bikeShopId),
                addBikeShop: addBikeShop
            })
        });

        if (response.ok) {
            Swal.fire({
                icon: 'success',
                title: 'Success',
                text: `Bike shop ${addBikeShop ? 'linked' : 'unlinked'} successfully!`
            });
            // Refresh the list
            fetchBikeShops();
        } else {
            const error = await response.json();
            Swal.fire({
                icon: 'error',
                title: 'Error',
                text: error.message || 'Could not perform this action.'
            });
        }
    } catch (error) {
        console.error('Error updating bike owner link:', error);
        Swal.fire({
            icon: 'error',
            title: 'Network Error',
            text: 'Sorry! An error occurred while performing this action.'
        });
    }
}

function attachFilterListeners() {
    countryInput.addEventListener('input', debounce(applyFilters));
    cityInput.addEventListener('input', debounce(applyFilters));

    document.getElementById('resetFilter').addEventListener('click', () => {
        countryInput.value = '';
        cityInput.value = '';
        renderBikeShops(allBikeShops);
    });
}

function showError(message) {
    bikeShopBody.innerHTML = `
        <tr>
            <td colspan="5" class="text-center py-4 text-danger">
                ${message}
            </td>
        </tr>
    `;
}
const editModalElement = document.getElementById('editBikeShopModal');
const editModal = new bootstrap.Modal(editModalElement);

function showValidationErrors(errors) {
    // Clear previous errors
    form.querySelectorAll('.is-invalid').forEach(el => el.classList.remove('is-invalid'));
    form.querySelectorAll('.invalid-feedback').forEach(el => el.remove());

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
    const bikeShopId = parseInt(row.id.replace('bike-shop-', ''));

    // Populate modal fields
    document.getElementById('editName').value = row.querySelector('td:nth-child(2)').textContent;
    document.getElementById('editCity').value = row.querySelector('td:nth-child(3)').textContent;
    document.getElementById('editCountry').value = row.querySelector('td:nth-child(4)').textContent;

    // Remove any previous click listeners before adding a new one
    const updateBtn = document.getElementById('updateBikeShopBtn');
    const newBtn = updateBtn.cloneNode(true); // clone to remove previous handlers
    updateBtn.parentNode.replaceChild(newBtn, updateBtn);

    newBtn.onclick = async function () {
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
                // Update the row
                row.querySelector('td:nth-child(2)').textContent = updatedBikeShop.name;
                row.querySelector('td:nth-child(3)').textContent = updatedBikeShop.city;
                row.querySelector('td:nth-child(4)').textContent = updatedBikeShop.country;
                Swal.fire({
                    icon: 'success',
                    title: 'Successful',
                    text: 'BikeShop successfully updated.'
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
            console.error('Error updating bike shop:', error);
            Swal.fire({
                icon: 'error',
                title: 'Network Error',
                text: 'Sorry! An error occurred while performing this action.'
            });
        }
    };

    editModal.show();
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
            Swal.fire({
                icon: 'success',
                title: 'Successful',
                text: 'BikeShop successfully created.'
            });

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
        console.error('Error creating bike shop:', error);
        Swal.fire({
            icon: 'error',
            title: 'Network Error',
            text: 'Sorry! An error occurred while performing this action.'
        });
    }
}

// Initialize the page
document.addEventListener('DOMContentLoaded', () => {
    fetchBikeShops();
    attachFilterListeners();
    attachEventListeners();
});