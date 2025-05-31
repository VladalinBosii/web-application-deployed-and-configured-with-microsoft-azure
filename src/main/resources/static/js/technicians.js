import { token, header } from './util/csrf.js';

const technicianDiv = document.getElementById('technician-body');
const bikeShopFilter = document.getElementById('bikeShopFilter');
const resetButton = document.getElementById('resetFilter');
const updateButton = document.getElementById('updateTechnicianBtn');
const bikeShopSelect = document.getElementById('bikeShops');

let currentEditRow = null;

const api = {
    getAllTechnicians: () => fetch("/api/technicians", { headers: { "Accept": "application/json" } }),
    searchTechnicians: (value) => fetch(`/api/technicians/search?value=${encodeURIComponent(value)}`, { headers: { "Accept": "application/json" } }),
    getBikeShopNames: () => fetch("/api/bike-shops/names", { headers: { "Accept": "application/json" } }),
    updateTechnician: (id, data) => fetch(`/api/technicians/${id}`, {
        method: 'PATCH',
        headers: { 'Content-Type': 'application/json', [header]: token },
        body: JSON.stringify(data)
    })
};


function fetchTechnicians() {
    api.getAllTechnicians()
        .then(response => response.json())
        .then(renderTechnicians)
        .catch(error => console.error("Error fetching technicians:", error));
}

function renderTechnicians(technicians) {
    technicianDiv.innerHTML = '';

    if (!technicians || technicians.length === 0) {
        technicianDiv.innerHTML = '<tr><td colspan="6" class="text-center text-muted">No technicians found.</td></tr>';
        return;
    }

    technicians.forEach((technician, index) => {
        const row = document.createElement('tr');
        row.id = `technician-${technician.id}`;
        row.className = 'clickable-row';
        row.innerHTML = `
            <td>${index + 1}</td>
            <td>${technician.firstName}</td>
            <td>${technician.lastName}</td>
            <td>${technician.email}</td>
            <td>${technician.bikeShopName}</td>
            <td></td>
        `;
        technicianDiv.appendChild(row);
    });

    attachEventListeners();
}

function attachEventListeners() {
    technicianDiv.addEventListener('click', (event) => {
        const row = event.target.closest('tr.clickable-row');
        if (row) {
            showEditModal(row);
        }
    });
}

function showEditModal(row) {
    currentEditRow = row;

    const firstName = row.querySelector('td:nth-child(2)').textContent;
    const lastName = row.querySelector('td:nth-child(3)').textContent;
    const email = row.querySelector('td:nth-child(4)').textContent;
    const bikeShopName = row.querySelector('td:nth-child(5)').textContent;

    document.getElementById('email').value = email;
    document.getElementById('firstName').value = firstName;
    document.getElementById('lastName').value = lastName;

    const options = Array.from(bikeShopSelect.options);
    const selectedOption = options.find(opt => opt.text === bikeShopName);
    bikeShopSelect.value = selectedOption ? selectedOption.value : '';

    const editModal = new bootstrap.Modal(document.getElementById('editTechnicianModal'));
    editModal.show();
}


async function loadBikeShopFilterOptions() {
    try {
        const response = await api.getBikeShopNames();
        if (!response.ok) throw new Error(`Failed to load bike shops: ${response.statusText}`);

        const bikeShops = await response.json();
        const filterSelect = document.getElementById('bikeShopFilter');

        filterSelect.innerHTML = '<option value="">-- Filter by bike shop --</option>';
        bikeShops.sort().forEach(shop => {
            const option = document.createElement('option');
            option.value = shop;
            option.textContent = shop;
            filterSelect.appendChild(option);
        });
    } catch (error) {
        console.error("Error loading bike shop filter options:", error);
    }
}

document.addEventListener('DOMContentLoaded', () => {
    const roleInput = document.getElementById('user-role');
    const userRoles = roleInput?.value || '';
    const isSuperAdmin = userRoles.includes('ROLE_SUPERADMIN');
    console.log("isSuperAdmin (from hidden input):", isSuperAdmin)

    if (isSuperAdmin) {
        bikeShopFilter.addEventListener('change', async () => {
            const selectedValue = bikeShopFilter.value;
            if (selectedValue === '') {
                fetchTechnicians();
            } else {
                console.log("Filtering by bike shop:", selectedValue);
                try {
                    const response = await api.searchTechnicians(selectedValue);
                    console.log("Status:", response.status);
                    if (response.status === 200) {
                        const technicians = await response.json();
                        renderTechnicians(technicians);
                    } else if (response.status === 204) {
                        technicianDiv.innerHTML = '<tr><td colspan="6" class="text-center text-muted">No technicians found.</td></tr>';
                    } else {
                        console.error("Error searching technicians", response.statusText);
                    }
                } catch (error) {
                    console.error("Error fetching filtered technicians:", error);
                }
            }
        });

        resetButton.addEventListener('click', () => {
            bikeShopFilter.value = '';
            fetchTechnicians();
        });

        updateButton.addEventListener('click', async () => {
            if (!currentEditRow) return;

            const technicianId = parseInt(currentEditRow.id.replace('technician-', ''));
            const updatedEmail = document.getElementById('email').value;
            const updatedFirstName = document.getElementById('firstName').value;
            const updatedLastName = document.getElementById('lastName').value;
            const updatedBikeShopId = bikeShopSelect.value;

            const updatedTechnician = {
                email: updatedEmail,
                firstName: updatedFirstName,
                lastName: updatedLastName,
                bikeShopId: updatedBikeShopId
            };

            try {
                const response = await api.updateTechnician(technicianId, updatedTechnician);
                if (response.ok) {
                    const selectedBikeShop = bikeShopSelect.options[bikeShopSelect.selectedIndex].text;
                    currentEditRow.querySelector('td:nth-child(2)').textContent = updatedFirstName;
                    currentEditRow.querySelector('td:nth-child(3)').textContent = updatedLastName;
                    currentEditRow.querySelector('td:nth-child(4)').textContent = updatedEmail;
                    currentEditRow.querySelector('td:nth-child(5)').textContent = selectedBikeShop;

                    alert('Technician updated successfully!');
                    bootstrap.Modal.getInstance(document.getElementById('editTechnicianModal')).hide();
                } else {
                    const error = await response.json();
                    alert(`Error: ${error.message}`);
                }
            } catch (error) {
                console.error('Error updating technician:', error);
                alert('An error occurred while updating the technician');
            }
        });
    }
    loadBikeShopFilterOptions();
    fetchTechnicians();
});
