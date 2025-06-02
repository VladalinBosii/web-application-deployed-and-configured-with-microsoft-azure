import {token, header} from './util/csrf.js'


let originalFormData = {};

document.addEventListener("DOMContentLoaded", () => {
    const roleInput = document.getElementById('user-role');
    const userRoles = roleInput?.value || '';
    const isTechnician = userRoles.includes('ROLE_TECHNICIAN');
    console.log("isTechnician (from hidden input):", isTechnician)

    const updateBtn = document.getElementById("modalUpdateBtn");
    const updateBikeBtn = document.getElementById("updateBikeBtn");

    const chassisNumberInput = document.getElementById("chassisNumber");
    const productionDateInput = document.getElementById("productionDate");
    const mileageInput = document.getElementById("mileage");
    const accuCapacityInput = document.getElementById("accuCapacity");
    const bikeModelSelect = document.getElementById("bikeModel");
    const bikeOwnerSelect = document.getElementById("bikeOwner");

    const editBikeModal = new bootstrap.Modal(document.getElementById("editBikeModal"));

    if (isTechnician) {
        updateBtn.addEventListener("click", async () => {
            const bikeId = getBikeIdFromUrl();
            try {
                const response = await fetch(`/api/bikes/${bikeId}`);
                if (!response.ok) throw new Error("Failed to fetch bike data.");
                const bike = await response.json();

                // Populate form
                chassisNumberInput.value = bike.chassisNumber || '';
                productionDateInput.value = bike.productionDate || '';
                mileageInput.value = bike.mileage || '';
                accuCapacityInput.value = bike.accuCapacity || '';

                await populateBikeModels(bike.bikeModelId);
                await populateBikeOwners(bike.ownerId);

                // Store original values
                originalFormData = {
                    chassisNumber: chassisNumberInput.value,
                    productionDate: productionDateInput.value,
                    mileage: mileageInput.value,
                    accuCapacity: accuCapacityInput.value,
                    bikeModelId: bikeModelSelect.value,
                    ownerId: bikeOwnerSelect.value
                };

                addFormChangeListeners();
                checkFormChanges();

                editBikeModal.show();
            } catch (error) {
                console.error("Error loading bike:", error);
            }
        });

        updateBikeBtn.addEventListener("click", async () => {
            const bikeId = getBikeIdFromUrl();

            const updatedBike = {
                chassisNumber: chassisNumberInput.value,
                productionDate: productionDateInput.value,
                mileage: parseFloat(mileageInput.value),
                accuCapacity: parseFloat(accuCapacityInput.value),
                bikeModelId: parseInt(bikeModelSelect.value),
                ownerId: parseInt(bikeOwnerSelect.value)
            };

            try {
                const response = await fetch(`/api/bikes/${bikeId}`, {
                    method: "PATCH",
                    headers: {
                        "Content-Type": "application/json",
                        [header]: token
                    },
                    body: JSON.stringify(updatedBike)
                });

                if (response.ok) {
                    Swal.fire({
                        icon: 'success',
                        title: 'Successful',
                        text: 'Bike successfully updated.'
                    }).then(() => {
                        setTimeout(() => {
                            location.reload();
                        }, 100); // Add a short delay to let modal fully close
                    });
                   // location.reload();
                } else {
                    Swal.fire({
                        icon: 'error',
                        title: 'Error',
                        text: 'Could not perform this action.'
                    });
                }

            } catch (error) {
                Swal.fire({
                    icon: 'error',
                    title: 'Network Error',
                    text: 'Sorry! An error occurred while performing this action.'
                });
                console.error("Error updating bike:", error);
            }
        });

        function getBikeIdFromUrl() {
            const urlParams = new URLSearchParams(window.location.search);
            return urlParams.get("id");
        }

        async function populateBikeModels(selectedId) {
            try {
                const response = await fetch("/api/bike-model");
                if (!response.ok) throw new Error("Failed to fetch models.");
                const models = await response.json();

                bikeModelSelect.innerHTML = models.map(model =>
                    `<option value="${model.id}" ${model.id === selectedId ? 'selected' : ''}>${model.brand} ${model.type}</option>`
                ).join("");
            } catch (error) {
                console.error("Error loading models:", error);
            }
        }

        async function populateBikeOwners(selectedId) {
            try {
                const response = await fetch("/api/bikeOwners");
                if (!response.ok) throw new Error("Failed to fetch owners.");
                const users = await response.json();

                bikeOwnerSelect.innerHTML = users.map(user =>
                    `<option value="${user.id}" ${user.id === selectedId ? 'selected' : ''}>${user.firstName} ${user.lastName}</option>`
                ).join("");
            } catch (error) {
                console.error("Error loading owners:", error);
            }
        }

        function checkFormChanges() {
            const isChanged =
                chassisNumberInput.value !== originalFormData.chassisNumber ||
                productionDateInput.value !== originalFormData.productionDate ||
                mileageInput.value !== originalFormData.mileage ||
                accuCapacityInput.value !== originalFormData.accuCapacity ||
                bikeModelSelect.value !== originalFormData.bikeModelId ||
                bikeOwnerSelect.value !== originalFormData.ownerId;

            updateBikeBtn.disabled = !isChanged;
        }

        function addFormChangeListeners() {
            [chassisNumberInput, productionDateInput, mileageInput, accuCapacityInput, bikeModelSelect, bikeOwnerSelect]
                .forEach(el => {
                    el.addEventListener("input", checkFormChanges);
                    el.addEventListener("change", checkFormChanges);
                });
        }
    }

});

