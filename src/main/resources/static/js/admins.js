import {token, header} from './util/csrf.js'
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
                row.className = 'clickable-row'; // Add clickable class
                row.innerHTML = `
                    <td>${index + 1}</td>
                    <td>${admin.firstName}</td>
                    <td>${admin.lastName}</td>
                    <td>${admin.email}</td>
                    <td>${admin.bikeShopName}</td>
                    <td></td> <!-- Empty cell for alignment -->
                `;

                adminsDiv.appendChild(row);
            });

            // Attach event listeners after rows are added to the DOM
            attachEventListeners();
        } else {
            console.error("Failed to fetch admins", response.statusText);
        }
    } catch (error) {
        console.error("Error fetching admins:", error);
    }
}

function attachEventListeners() {
    // Handle row clicks for showing edit modal
    adminsDiv.addEventListener('click', (event) => {
        const row = event.target.closest('tr.clickable-row');
        if (row) {
            showEditModal(row);
        }
    });
}

function showEditModal(row) {
    const adminId = parseInt(row.id.replace('admin-', ''));
    const firstName = row.querySelector("td:nth-child(2)").textContent;
    const lastName = row.querySelector("td:nth-child(3)").textContent;
    const email = row.querySelector("td:nth-child(4)").textContent;
    const bikeShopName = row.querySelector("td:nth-child(5)").textContent;

    // Populate the modal form fields
    document.getElementById("email").value = email;
    document.getElementById("firstName").value = firstName;
    document.getElementById("lastName").value = lastName;

    // Set the bike shop dropdown value
    const bikeShopSelect = document.getElementById("bikeShops");
    const options = Array.from(bikeShopSelect.options);
    const selectedOption = options.find(opt => opt.text === bikeShopName);

    if (selectedOption) {
        bikeShopSelect.value = selectedOption.value;
    } else {
        console.error("Bike shop not found:", bikeShopName);
        bikeShopSelect.value = "";
    }

    // Show the modal
    const editModal = new bootstrap.Modal(document.getElementById("editAdminModal"));
    editModal.show();

    // Handle the Update button click
    document.getElementById("updateAdminBtn").onclick = async function() {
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
                    "Content-Type": "application/json",
                    [header]: token
                },
                body: JSON.stringify(updatedAdmin)
            });

            if (response.ok) {
                // Update the table row
                row.querySelector("td:nth-child(2)").textContent = updatedFirstName;
                row.querySelector("td:nth-child(3)").textContent = updatedLastName;
                row.querySelector("td:nth-child(4)").textContent = updatedEmail;

                // Update bike shop name
                const selectedOption = bikeShopSelect.options[bikeShopSelect.selectedIndex];
                row.querySelector("td:nth-child(5)").textContent = selectedOption.text;

                Swal.fire({
                    icon: 'success',
                    title: 'Successful',
                    text: 'Information successfuly updated!.'
                });
            } else {
                const error = await response.json();
                Swal.fire({
                    icon: 'error',
                    title: 'Error',
                    text: 'Could not perform this action.'
                });
            }
        } catch (error) {
            console.error("Error updating admin:", error);
            Swal.fire({
                icon: 'error',
                title: 'Network Error',
                text: 'Sorry! An error occurred while performing this action.'
            });
        }

        editModal.hide();
    };
}

// Fetch admins when the page loads
fetchAdmins();