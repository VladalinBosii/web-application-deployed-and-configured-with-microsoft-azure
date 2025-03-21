document.addEventListener('DOMContentLoaded', function () {
    const deleteButtons = document.querySelectorAll('.delete-admin-btn');
    deleteButtons.forEach(deleteButton => {
        deleteButton.addEventListener('click', deleteAdmin)
    })

    const editButtons = document.querySelectorAll(".edit-admin-btn");
    editButtons.forEach(editButton => {
        editButton.addEventListener('click', updateAdmin)
    })

})

async function deleteAdmin(event) {
    const button = event.target.closest('button');
    const tableRow = button.closest('tr');
    const adminId = parseInt(tableRow.id.replace('admin-', ''));

    if (isNaN(adminId)) {
        console.error('Invalid Technician Id : ' + adminId);
        return;
    }
    try {
        const response = await fetch(`/api/admins/${adminId}`,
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

async function updateAdmin(event) {
    const button = event.target.closest('button');
    const row = button.closest("tr");
    const adminId = parseInt(row.id.replace('admin-', ''));
    const firstName = row.querySelector("td:nth-child(2)").textContent;
    const lastName = row.querySelector("td:nth-child(3)").textContent;
    const email = row.querySelector("td:nth-child(4)").textContent;
    const bikeShopName = row.querySelector("td:nth-child(5)").textContent;

    document.getElementById("email").value = email;
    document.getElementById("firstName").value = firstName;
    document.getElementById("lastName").value = lastName;

    const bikeShopSelect = document.getElementById("bikeShops");
    const options = Array.from(bikeShopSelect.options);
    const selectedOption = options.find(opt => opt.text === bikeShopName);
    if (selectedOption) {
        bikeShopSelect.value = selectedOption.value;
    } else {
        console.error("Bike shop not found:", bikeShopName);
        bikeShopSelect.value = "";
    }

    const editModal = new bootstrap.Modal(document.getElementById("editAdminModal"));
    editModal.show();

    document.getElementById("updateAdminBtn").addEventListener("click", async function () {
        const updatedEmail = document.getElementById("email").value;
        const updatedFirstName = document.getElementById("firstName").value;
        const updatedLastName = document.getElementById("lastName").value;
        const updatedBikeShopId = document.getElementById("bikeShops").value;

        const updatedAdmin = {
            email: updatedEmail,
            firstName: updatedFirstName,
            lastName: updatedLastName,
            bikeShopId: updatedBikeShopId
        };

        try {
            const response = await fetch(`/api/admins/${adminId}`, {
                method: "PATCH",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(updatedAdmin)
            });

            if (response.ok) {
                row.querySelector("td:nth-child(2)").textContent = updatedFirstName;
                row.querySelector("td:nth-child(3)").textContent = updatedLastName;
                row.querySelector("td:nth-child(4)").textContent = updatedEmail;

                const selectedOption = bikeShopSelect.options[bikeShopSelect.selectedIndex];
                row.querySelector("td:nth-child(5)").textContent = selectedOption.text;

                alert("Admin updated successfully!");
            } else {
                const error = await response.json();
                alert(`Error: ${error.message}`);
            }
        } catch (error) {
            console.error("Error updating admin:", error);
            alert("An error occurred while updating the admin");
        }

        editModal.hide();
    }, { once: true }); // Use { once: true } to prevent multiple listeners
}