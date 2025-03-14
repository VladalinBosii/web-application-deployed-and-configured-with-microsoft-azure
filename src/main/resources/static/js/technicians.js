document.addEventListener('DOMContentLoaded', function () {
    const deleteButtons = document.querySelectorAll('.btn-danger');
    deleteButtons.forEach(deleteButton => {
        deleteButton.addEventListener('click', deleteTechnician)
    })

    const editButtons = document.querySelectorAll(".edit-technician-btn");
    editButtons.forEach(editButton => {
        editButton.addEventListener('click', updateTechnician)
    })

})

async function deleteTechnician(event) {
    const button = event.target.closest('button');
    const tableRow = button.closest('tr');
    const technicianId = parseInt(tableRow.id.replace('technician-', ''));

    if (isNaN(technicianId)) {
        console.error('Invalid Technician Id : ' + technicianId);
        return;
    }
    try {
        const response = await fetch(`/api/admin/delete-technician/${technicianId}`,
            {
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
    const row = button.closest("tr");
    const technicianId = parseInt(row.id.replace('technician-', ''));
    const firstName = row.querySelector("td:nth-child(2)").textContent;
    const lastName = row.querySelector("td:nth-child(3)").textContent;

    // Populate the modal form fields
    document.getElementById("firstName").value = firstName;
    document.getElementById("lastName").value = lastName;

    // Show the modal
    const editModal = new bootstrap.Modal(document.getElementById("editTechnicianModal"));
    editModal.show();

    // Handle the Update button click
    document.getElementById("updateTechnicianBtn").addEventListener("click", async function () {
        const updatedFirstName = document.getElementById("firstName").value;
        const updatedLastName = document.getElementById("lastName").value;

        // Prepare the updated technician data
        const updatedTechnician = {
            firstName: updatedFirstName,
            lastName: updatedLastName
        };

        try {
            // Send a PATCH request to update the technician
            const response = await fetch(`/api/admin/update-technician/${technicianId}`, {
                method: "PATCH",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(updatedTechnician)
            });

            if (response.ok) {
                // Reload the page or update the table row dynamically
                const updatedData = await response.json();

                // Update row in the table without refreshing
                row.querySelector("td:nth-child(2)").textContent = updatedData.firstName;
                row.querySelector("td:nth-child(3)").textContent = updatedData.lastName;

                alert("Technician updated successfully!");
            } else {
                console.error("Failed to update technician:", response.statusText);
            }
        } catch (error) {
            console.error("Error updating technician:", error);
        }

        // Close the modal
        editModal.hide();
    });
}
