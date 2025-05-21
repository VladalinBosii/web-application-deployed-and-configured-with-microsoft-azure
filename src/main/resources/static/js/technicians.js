let token = '';
let header = '';

document.addEventListener('DOMContentLoaded', () => {
    token = document.querySelector('meta[name="_csrf"]')?.content || '';
    header = document.querySelector('meta[name="_csrf_header"]')?.content || '';
});

const technicianDiv = document.getElementById('technician-body');

async function fetchTechnicians() {
    try {
        const response = await fetch("/api/technicians", {
            headers: {
                "Accept": "application/json"
            }
        });

        if (response.status === 200) {
            const technicians = await response.json();
            technicianDiv.innerHTML = '';

            technicians.forEach((technician, index) => {
                const row = document.createElement('tr');
                row.id = `technician-${technician.id}`;
                row.className = 'clickable-row';  // Add clickable class
                row.innerHTML = `
                    <td>${index + 1}</td>
                    <td>${technician.firstName}</td>
                    <td>${technician.lastName}</td>
                    <td>${technician.email}</td>
                    <td>${technician.bikeShopName}</td>
                    <td></td> <!-- Empty cell for alignment -->
                `;
                technicianDiv.appendChild(row);
            });

            // Attach event listeners after rows are added to the DOM
            attachEventListeners();
        } else {
            console.error("Failed to fetch technicians", response.statusText);
        }
    } catch (error) {
        console.error("Error fetching technicians:", error);
    }
}

function attachEventListeners() {
    // Handle row clicks for showing edit modal
    technicianDiv.addEventListener('click', (event) => {
        const row = event.target.closest('tr.clickable-row');
        if (row) {
            showEditModal(row);
        }
    });
}

function showEditModal(row) {
    const technicianId = parseInt(row.id.replace('technician-', ''));
    const firstName = row.querySelector('td:nth-child(2)').textContent;
    const lastName = row.querySelector('td:nth-child(3)').textContent;
    const email = row.querySelector('td:nth-child(4)').textContent;
    const bikeShopName = row.querySelector('td:nth-child(5)').textContent;

    // Populate the modal form fields
    document.getElementById('email').value = email;
    document.getElementById('firstName').value = firstName;
    document.getElementById('lastName').value = lastName;

    // Set the bike shop dropdown value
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
    const editModal = new bootstrap.Modal(document.getElementById('editTechnicianModal'));
    editModal.show();

    // Handle the Update button click
    document.getElementById('updateTechnicianBtn').onclick = async function() {
        const updatedEmail = document.getElementById('email').value;
        const updatedFirstName = document.getElementById('firstName').value;
        const updatedLastName = document.getElementById('lastName').value;
        const updatedBikeShopId = document.getElementById('bikeShops').value;

        const updatedTechnician = {
            email: updatedEmail,
            firstName: updatedFirstName,
            lastName: updatedLastName,
            bikeShopId: updatedBikeShopId
        };

        try {
            const response = await fetch(`/api/technicians/${technicianId}`, {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json',[header]: token
                },
                body: JSON.stringify(updatedTechnician)
            });

            if (response.ok) {
                // Update the table row dynamically
                row.querySelector('td:nth-child(2)').textContent = updatedFirstName;
                row.querySelector('td:nth-child(3)').textContent = updatedLastName;
                row.querySelector('td:nth-child(4)').textContent = updatedEmail;

                // Update bike shop name using the selected option's text
                const selectedBikeShop = bikeShopSelect.options[bikeShopSelect.selectedIndex];
                row.querySelector('td:nth-child(5)').textContent = selectedBikeShop.text;

                alert('Technician updated successfully!');
            } else {
                const error = await response.json();
                alert(`Error: ${error.message}`);
            }
        } catch (error) {
            console.error('Error updating technician:', error);
            alert('An error occurred while updating the technician');
        }

        // Close the modal
        editModal.hide();
    };
}

fetchTechnicians();