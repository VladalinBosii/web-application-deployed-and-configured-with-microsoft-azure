const bikesDiv = document.getElementById('bikes');
const bikeModelSelect = document.getElementById('bikeModel');
const bikeOwnerSelect = document.getElementById('bikeOwner');

// Fetch all required data
async function fetchInitialData() {
    try {
        const [bikesResponse, modelsResponse, ownersResponse] = await Promise.all([
            fetch("/api/bikes", { headers: { "Accept": "application/json" }}),
            fetch("/api/bike-model", { headers: { "Accept": "application/json" }}),
            fetch("/api/bikeOwners", { headers: { "Accept": "application/json" }})
        ]);

        if (!bikesResponse.ok || !modelsResponse.ok || !ownersResponse.ok) {
            throw new Error('Failed to fetch initial data');
        }

        const bikes = await bikesResponse.json();
        const models = await modelsResponse.json();
        const owners = await ownersResponse.json();

        return { bikes, models, owners };
    } catch (error) {
        console.error("Error fetching data:", error);
        throw error;
    }
}

// Populate bike models dropdown
function populateModelSelect(models) {
    bikeModelSelect.innerHTML = models.map(model =>
        `<option value="${model.id}">${model.brand} ${model.type}</option>`
    ).join('');
}

// Populate bike owners dropdown
function populateOwnerSelect(owners) {
    bikeOwnerSelect.innerHTML = owners.map(owner =>
        `<option value="${owner.id}">${owner.firstName} ${owner.lastName}</option>`
    ).join('');
}

// Render bike cards
function renderBikes(bikes) {
    bikesDiv.innerHTML = bikes.map(bike => `
        <div class="col-md-4 mb-4">
            <div class="card h-100">
                <div class="card-body">
                    <h5 class="card-title">${bike.brand} ${bike.type}</h5>
                    <p class="card-text">
                        <strong>Chassis:</strong> ${bike.chassisNumber}<br>
                        <strong>Production Date:</strong> ${new Date(bike.productionDate).toLocaleDateString()}<br>
                        <strong>Owner:</strong> ${bike.ownerFirstName} ${bike.ownerLastName}
                    </p>
                    <div class="mt-auto">
                        <a href="/bike?id=${bike.id}" class="btn btn-primary">View Details</a>
                    </div>
                </div>
            </div>
        </div>
    `).join('');
}

async function fetchAndRenderBikes() {
    try {
        bikesDiv.innerHTML = '<div class="col-12 text-center"><div class="spinner-border" role="status"></div></div>';

        const { bikes, models, owners } = await fetchInitialData();

        populateModelSelect(models);
        populateOwnerSelect(owners);
        renderBikes(bikes);

    } catch (error) {
        console.error("Error:", error);
        bikesDiv.innerHTML = `
            <div class="col-12">
                <div class="alert alert-danger" role="alert">
                    Failed to load data. Please try again later.
                </div>
            </div>
        `;
    }
}

// Create bike function
async function createBike(event) {
    event.preventDefault();

    const newBike = {
        chassisNumber: document.getElementById('chassisNumber').value,
        productionDate: document.getElementById('productionDate').value,
        mileage: parseFloat(document.getElementById('mileage').value),
        accuCapacity: parseFloat(document.getElementById('accuCapacity').value),
        modelId: parseInt(bikeModelSelect.value),
        ownerId: parseInt(bikeOwnerSelect.value)
    };

    try {
        const response = await fetch('/api/bikes', {
        method: 'POST',
            headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(newBike)
    });

    if (response.ok) {
        await fetchAndRenderBikes();
        const modal = bootstrap.Modal.getInstance(document.getElementById('createBikeModal'));
        modal.hide();
        document.getElementById('createBikeForm').reset();
        alert('Bike created successfully!');
    } else {
        const error = await response.json();
        alert(`Error: ${error.message}`);
    }
} catch (error) {
    console.error('Error creating bike:', error);
    alert('An error occurred while creating the bike');
}
}

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    fetchAndRenderBikes();
    document.getElementById('createBikeBtn').addEventListener('click', createBike);
});