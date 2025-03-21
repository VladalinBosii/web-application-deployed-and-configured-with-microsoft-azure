const adminsDiv = document.getElementById('admin-body');

async function fetchAdmins() {
    try {
        const response = await fetch("/api/admins", {
            headers: {
                "Accept": "application/json"
            }
        });

        if (response.status === 200) {
            const admins = await response.json();
            adminsDiv.innerHTML = ''; // Clear existing content

            admins.forEach((admin, index) => {
                const row = document.createElement('tr');
                row.id = `admin-${admin.id}`;

                row.innerHTML = `
                    <td>${index + 1}</td>
                    <td>${admin.firstName}</td>
                    <td>${admin.lastName}</td>
                    <td>${admin.email}</td>
                    <td>${admin.bikeShopName}</td>
                    <td>
                        <button type="button" class="btn btn-info btn-sm details-admin-btn">
                            <i class="bi bi-clipboard-check"></i>
                        </button>
                        <button type="button" class="btn btn-primary btn-sm edit-admin-btn">
                            <i class="bi bi-pencil-square"></i>
                        </button>
                        <button type="button" class="btn btn-danger btn-sm delete-admin-btn">
                            <i class="bi bi-trash-fill"></i>
                        </button>
                    </td>
                `;

                adminsDiv.appendChild(row);
            });

            // Attach event listeners after buttons are added to the DOM
            attachEventListeners();
        } else {
            console.error("Failed to fetch admins", response.statusText);
        }
    } catch (error) {
        console.error("Error fetching admins:", error);
    }
}

function attachEventListeners() {
    const deleteButtons = document.querySelectorAll('.delete-admin-btn');
    deleteButtons.forEach(deleteButton => {
        deleteButton.addEventListener('click', deleteAdmin);
    });

    const editButtons = document.querySelectorAll(".edit-admin-btn");
    editButtons.forEach(editButton => {
        editButton.addEventListener('click', updateAdmin);
    });
}

async function deleteAdmin(event) {
    const button = event.target.closest('button');
    const tableRow = button.closest('tr');
    const adminId = parseInt(tableRow.id.replace('admin-', ''));

    if (isNaN(adminId)) {
        console.error('Invalid Admin Id : ' + adminId);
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
            console.error('Unable to delete Admin');
            alert('Unable to delete Admin');
        }

    } catch (error) {
        console.error(error);
        alert('An error occurred while deleting the admin');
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

// Fetch admins when the page loads
fetchAdmins();