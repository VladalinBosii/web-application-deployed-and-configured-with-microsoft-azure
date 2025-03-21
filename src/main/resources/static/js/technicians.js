document.addEventListener('DOMContentLoaded', function () {
    const deleteButtons = document.querySelectorAll('.delete-technician-btn');
    deleteButtons.forEach(deleteButton => {
        deleteButton.addEventListener('click', deleteTechnician);
    });

    const editButtons = document.querySelectorAll('.edit-technician-btn');
    editButtons.forEach(editButton => {
        editButton.addEventListener('click', updateTechnician);
    });
});

async function deleteTechnician(event) {
    const button = event.target.closest('button');
    const tableRow = button.closest('tr');
    const technicianId = parseInt(tableRow.id.replace('technician-', ''));

    if (isNaN(technicianId)) {
        console.error('Invalid Technician Id: ' + technicianId);
        return;
    }

    try {
        const response = await fetch(`/api/technicians/${technicianId}`, {
            method: 'DELETE'
        });

        if (response.status === 204) {
            tableRow.remove();
        } else {
            console.error('Unable to delete Technician');
            alert('Unable to delete Technician');
        }
    } catch (error) {
        console.error(error);
        alert('An error occurred while deleting the technician');
    }
}

async function updateTechnician(event) {
    const button = event.target.closest('button');
    const row = button.closest('tr');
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
    document.getElementById('updateTechnicianBtn').addEventListener('click', async function () {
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
                    'Content-Type': 'application/json'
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
    }, { once: true }); // Use { once: true } to prevent multiple listeners
}