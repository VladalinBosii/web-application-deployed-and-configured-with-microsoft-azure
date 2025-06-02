import {token, header} from './util/csrf.js'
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
                'Content-Type': 'application/json',
                [header]: token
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
            `;

            tableBody.appendChild(newRow);
            const createModal = bootstrap.Modal.getInstance(document.getElementById('createBikeOwnerModal'));
            createModal.hide();
            document.getElementById('createBikeOwnerForm').reset();
            Swal.fire({
                icon: 'success',
                title: 'Successful',
                text: 'Bike owner successfully created.'
            });
        }

        else {
            Swal.fire({
                icon: 'error',
                title: 'Error',
                text: 'Could not perform this action.'
            });
            const error = await response.json();
            console.log(`Error: ${error.message}`);
        }
    } catch (error) {
        Swal.fire({
            icon: 'error',
            title: 'Network Error',
            text: 'Sorry! An error occurred while performing this action.'
        });
        console.error('Error creating bike owner:', error);
    }
}
// Initial fetch
fetchBikeOwners();