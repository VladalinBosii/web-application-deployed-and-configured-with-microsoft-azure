let token = '';
let header = '';

document.addEventListener('DOMContentLoaded', () => {
    token = document.querySelector('meta[name="_csrf"]')?.content || '';
    header = document.querySelector('meta[name="_csrf_header"]')?.content || '';
});

document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("bikeForm");
    const messageDiv = document.getElementById("message");
    const createButton = document.getElementById("createButton");

    form.addEventListener("submit", async function (event) {
        event.preventDefault();
        createButton.disabled = true;
        createButton.innerText = "Creating...";

        // Collect form data
        const bikeData = {
            ownerId: document.getElementById('owner').item(0)?.value,
            modelId: document.getElementById('model').item(0)?.value,
            chassisNumber: document.getElementById('chasisNumber').value,
            productionDate: document.getElementById('productionDate').value,
            accuCapacity: document.getElementById('capacity').value,
            mileage: document.getElementById('mileage').value
        };

        try {
            const response = await fetch("/api/bikes", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json", [header]: token
                },
                body: JSON.stringify(bikeData)
            });

            if (response.ok) {
                form.reset();
                showMessage("Bike created successfully!", "success");
            } else {
                showMessage("Error creating bike. Please try again.", "danger");
            }
        } catch (error) {
            showMessage("Server error. Please try later.", "danger");
        }

        createButton.disabled = false;
        createButton.innerText = "Create Bike";
    });

    function showMessage(text, type) {
        messageDiv.className = `alert alert-${type}`;
        messageDiv.innerText = text;
        messageDiv.classList.remove("d-none");
    }
});

const bikeOwner = document.getElementById("owner");
const bikeModel = document.getElementById("model");

async function fetchBikeOwners() {
    if (!bikeOwner) {
        console.error("Error: The 'owner' select element was not found in the DOM.");
        return;
    }
    try {
        const response = await fetch("/api/bikeOwners", {
            headers: {
                "Accept": "application/json"
            }
        });

        if (response.status === 200) {
            /**
             * @type {[{id: number, firstName: string, lastName: string}]}
             */
            const bikeOwners = await response.json();
            for (const owner of bikeOwners) {
                bikeOwner.innerHTML += `<option value="${owner.id}">${owner.firstName} ${owner.lastName}</option>`
            }
        } else {
            bikeOwner.innerHTML += `<option value="">Something went wrong</option>`
        }
    } catch (error) {
        console.error("Error fetching bike owners:", error);
    }
}

async function fetchBikeModels() {
    try {
        const response = await fetch("/api/bikeModel",
            {
                headers: {
                    "Accept": "application/json"
                }
            });
        if (response.status === 200) {
            /**
             * @type {[{id: number, brand: string}]}
             */
            const bikeModels = await response.json();
            for (const modelBike of bikeModels) {
                bikeModel.innerHTML += `<option value="${modelBike.id}">${modelBike.brand}</option>`
            }
        } else {
            bikeModel.innerHTML += `<option value="">Something went wrong</option>`
        }
    }catch (error) {
        console.error("Error fetching bike models:", error);
    }
}
fetchBikeOwners();
fetchBikeModels()