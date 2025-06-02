import {token, header} from './util/csrf.js'

document.addEventListener("DOMContentLoaded", () => {

    const bikeSizes = ['S','M','L','XL'];
    const powerTrains = ['BELT','FRONT_HUB','REAR_HUB','DUAL_HUB','MID_DRIVE','SHAFT'];

    const bikeSizeSelect = document.getElementById("bikeSize");
    const powerTrainSelect = document.getElementById("powerTrain");

    function populateSelect(selectElement, options) {
        selectElement.innerHTML = '';
        options.forEach((option) => {
            const opt = document.createElement("option");
            opt.value = option;
            opt.textContent = option;
            selectElement.appendChild(opt);
        });
    }

    function showValidationErrors(errors) {
        // Clear previous errors
        form.querySelectorAll('.is-invalid').forEach(el => el.classList.remove('is-invalid'));
        form.querySelectorAll('.invalid-feedback').forEach(el => el.remove());

        Object.entries(errors).forEach(([field, message]) => {
            const input = document.getElementById(field);
            if (input) {
                input.classList.add('is-invalid');
                const errorDiv = document.createElement('div');
                errorDiv.className = 'invalid-feedback';
                errorDiv.textContent = message;
                input.parentNode.appendChild(errorDiv);
            }
        });
    }

    populateSelect(bikeSizeSelect, bikeSizes);
    populateSelect(powerTrainSelect, powerTrains);

    const createBtn = document.getElementById("createBikeModelBtn");
    const form = document.getElementById("createBikeModelForm");

    createBtn.addEventListener("click", async () => {
        const data = {
            brand: document.getElementById("brand").value.trim(),
            type: document.getElementById("type").value.trim(),
            bikeSize: document.getElementById("bikeSize").value,
            gearType: document.getElementById("gearType").value.trim(),
            engineType: document.getElementById("engineType").value.trim(),
            powertrain: document.getElementById("powerTrain").value,
            maxSupport: parseFloat(document.getElementById("maxSupport").value),
            enginePowerMax: parseFloat(document.getElementById("enginePowerMax").value),
            enginePowerNominal: parseFloat(document.getElementById("enginePowerNominal").value),
            engineTorque: parseFloat(document.getElementById("engineTorque").value)
        };

        try {
            const response = await fetch("/api/bike-model", {
                method: "POST",
                headers: {
                    'Content-Type': 'application/json' , [header]: token
                },
                body: JSON.stringify(data)
            });
            if (response.ok) {
                form.reset();
                const modal = bootstrap.Modal.getInstance(document.getElementById("createBikeModelModal"));
                modal.hide();
                Swal.fire({ icon: 'success', title: 'Created', text: 'Bike model created successfully' });
            } else if (response.status === 400) {
                const errors = await response.json();
                showValidationErrors(errors);
            } else {
                Swal.fire({
                    icon: 'error',
                    title: 'Error',
                    text: 'Could not perform this action.'
                });

            }
        } catch (error) {
            console.error("Error creating bike model:", error);
            Swal.fire({
                icon: 'error',
                title: 'Network Error',
                text: 'Sorry! An error occurred while performing this action.'
            });
        }
    })
})