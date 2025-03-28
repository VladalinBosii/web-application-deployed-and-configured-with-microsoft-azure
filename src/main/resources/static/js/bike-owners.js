const bikeOwnerDiv = document.getElementById('bike-owner-body');

async function fetchBikeOwners() {
    try {
        const response = await fetch("/api/bikeOwners", {
            headers: {
                "Accept": "application/json"
            }
        });

        if (response.status === 200) {
            const bikeOwners = await response.json();
            bikeOwnerDiv.innerHTML = '';

            bikeOwners.forEach((bikeOwner, index) => {
                const row = document.createElement('tr');
                row.id = `bike-owner-${bikeOwner.id}`;

                row.innerHTML = `
                    <td>${index + 1}</td>
                    <td>${bikeOwner.firstName}</td>
                    <td>${bikeOwner.lastName}</td>
                    <td>${bikeOwner.email}</td>
                    <td>
                        <button type="button" class="btn btn-primary btn-sm edit-bike-owner-btn">
                            <i class="bi bi-pencil-square"></i>
                        </button>
                    </td>
                `;

                bikeOwnerDiv.appendChild(row);
            });

            attachEventListeners();
        } else {
            console.error("Failed to fetch bike owners", response.statusText);
        }
    } catch (error) {
        console.error("Error fetching bike owners:", error);
    }
}

function attachEventListeners() {
    const editButtons = document.querySelectorAll('.edit-bike-owner-btn');
    editButtons.forEach(editButton => {
        editButton.addEventListener('click', updateBikeOwner);
    });

    document.getElementById('createBikeOwnerBtn').addEventListener('click', createBikeOwner);
}

async function createBikeOwner() {
    const firstName = document.getElementById('createFirstName').value;
    const lastName = document.getElementById('createLastName').value;
    const email = document.getElementById('createEmail').value;

    const newBikeOwner = {
        firstName: firstName,
        lastName: lastName,
        email: email
    };

    try {
        const response = await fetch('/api/bikeOwners', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(newBikeOwner)
        });

        if (response.ok) {
            const createdBikeOwner = await response.json();

            const tableBody = document.querySelector('#bike-owner-body');
            const newRow = document.createElement('tr');
            newRow.id = `bike-owner-${createdBikeOwner.id}`;

            newRow.innerHTML = `
                <td>${tableBody.children.length + 1}</td>
                <td>${createdBikeOwner.firstName}</td>
                <td>${createdBikeOwner.lastName}</td>
                <td>${createdBikeOwner.email}</td>
                <td>
                    <button type="button" class="btn btn-primary btn-sm edit-bike-owner-btn">
                        <i class="bi bi-pencil-square"></i>
                    </button>
                </td>
            `;

            tableBody.appendChild(newRow);
            newRow.querySelector('.edit-bike-owner-btn').addEventListener('click', updateBikeOwner);

            const createModal = bootstrap.Modal.getInstance(document.getElementById('createBikeOwnerModal'));
            createModal.hide();
            document.getElementById('createBikeOwnerForm').reset();
            alert('Bike owner created successfully!');
        } else {
            const error = await response.json();
            alert(`Error: ${error.message}`);
        }
    } catch (error) {
        console.error('Error creating bike owner:', error);
        alert('An error occurred while creating the bike owner');
    }
}

async function updateBikeOwner(event) {
    const button = event.target.closest('button');
    const row = button.closest('tr');
    const bikeOwnerId = parseInt(row.id.replace('bike-owner-', ''));

    // Populate modal with current values
    document.getElementById('editFirstName').value = row.querySelector('td:nth-child(2)').textContent;
    document.getElementById('editLastName').value = row.querySelector('td:nth-child(3)').textContent;
    document.getElementById('editEmail').value = row.querySelector('td:nth-child(4)').textContent;

    const editModal = new bootstrap.Modal(document.getElementById('editBikeOwnerModal'));
    editModal.show();

    document.getElementById('updateBikeOwnerBtn').addEventListener('click', async function () {
        const updatedBikeOwner = {
            firstName: document.getElementById('editFirstName').value,
            lastName: document.getElementById('editLastName').value,
            email: document.getElementById('editEmail').value
        };

        try {
            const response = await fetch(`/api/bikeOwners/${bikeOwnerId}`, {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(updatedBikeOwner)
            });

            if (response.ok) {
                row.querySelector('td:nth-child(2)').textContent = updatedBikeOwner.firstName;
                row.querySelector('td:nth-child(3)').textContent = updatedBikeOwner.lastName;
                row.querySelector('td:nth-child(4)').textContent = updatedBikeOwner.email;
                alert('Bike owner updated successfully!');
            } else {
                const error = await response.json();
                alert(`Error: ${error.message}`);
            }
        } catch (error) {
            console.error('Error updating bike owner:', error);
            alert('An error occurred while updating the bike owner');
        }
        editModal.hide();
    }, { once: true });
}

// Initial fetch
fetchBikeOwners();