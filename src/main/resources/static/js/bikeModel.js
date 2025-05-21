let token = '';
let header = '';

document.addEventListener('DOMContentLoaded', () => {
    token = document.querySelector('meta[name="_csrf"]')?.content || '';
    header = document.querySelector('meta[name="_csrf_header"]')?.content || '';
});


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
                const result = await response.json();
                alert("Bike model created successfully!");
                form.reset();
                const modal = bootstrap.Modal.getInstance(document.getElementById("createBikeModelModal"));
                modal.hide();
            } else if (response.status === 400) {
                alert("Invalid input. Please check your form.");
            } else {
                alert("Failed to create bike model.");
            }
        } catch (error) {
            console.error("Error creating bike model:", error);
            alert("Something went wrong. Try again later.");
        }
    })
})