const bikesDiv = document.getElementById('bikes');

// Fetch bikes data
async function fetchBikes() {
    try {
        const response = await fetch("/api/bikes", {
            headers: { "Accept": "application/json" }
        });

        if (!response.ok) {
            throw new Error('Failed to fetch bikes data');
        }

        return await response.json();
    } catch (error) {
        console.error("Error fetching bikes:", error);
        throw error;
    }
}

// Render bike cards
function renderBikes(bikes) {
    if (bikes.length === 0) {
        bikesDiv.innerHTML = `
            <div class="col-12">
                <div class="alert alert-info" role="alert">
                    No bikes available.
                </div>
            </div>
        `;
        return;
    }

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

async function loadAndDisplayBikes() {
    try {
        bikesDiv.innerHTML = '<div class="col-12 text-center"><div class="spinner-border" role="status"></div></div>';
        const bikes = await fetchBikes();
        renderBikes(bikes);
    } catch (error) {
        console.error("Error:", error);
        bikesDiv.innerHTML = `
            <div class="col-12">
                <div class="alert alert-danger" role="alert">
                    Failed to load bikes. Please try again later.
                </div>
            </div>
        `;
    }
}

// Initialize
document.addEventListener('DOMContentLoaded', loadAndDisplayBikes);