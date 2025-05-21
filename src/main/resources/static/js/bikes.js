const bikesDiv = document.getElementById('bikes');
let allBikes = [];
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
                <div class="alert alert-info text-center" role="alert">
                    <i class="bi bi-info-circle-fill me-2"></i>
                    No bikes available at the moment. Please check back later.
                </div>
            </div>
        `;
        return;
    }

    bikesDiv.innerHTML = bikes.map(bike => `
        <div class="col-md-4">
            <div class="card h-100 bike-card">
                <div class="card-body d-flex flex-column">
                    <h5 class="card-title">${bike.brand} ${bike.type}</h5>
                    <p class="card-text">
                        <i class="bi bi-upc-scan bike-feature-icon"></i>
                        <strong>Chassis:</strong> ${bike.chassisNumber}<br>
                        
                        <i class="bi bi-calendar-date bike-feature-icon"></i>
                        <strong>Production Date:</strong> ${new Date(bike.productionDate).toLocaleDateString()}<br>
                        
                        <i class="bi bi-person bike-feature-icon"></i>
                        <strong>Owner:</strong> ${bike.ownerFirstName} ${bike.ownerLastName}
                    </p>
                    <div class="mt-auto text-center">
                        <a href="/bike?id=${bike.id}" class="btn btn-primary">
                            <i class="bi bi-arrow-right-circle me-2"></i>View Details
                        </a>
                    </div>
                </div>
            </div>
        </div>
    `).join('');
}

function filterBikes() {
    const brand = document.getElementById('brandFilter').value;
    const type = document.getElementById('typeFilter').value;

    let filteredBikes = [...allBikes];

    if (brand) {
        filteredBikes = filteredBikes.filter(bike => bike.brand === brand);
    }
    if (type) {
        filteredBikes = filteredBikes.filter(bike => bike.type === type);
    }

    renderBikes(filteredBikes);
}

async function initializeFilters() {
    try {
        const response = await fetch('/api/bike-model/filters');
        if (!response.ok) throw new Error('Failed to fetch filters');

        const { brands, types } = await response.json();

        populateDropdown('typeFilter', types);
        populateDropdown('brandFilter', brands);

        // Set up filter change listeners
        document.getElementById('brandFilter').addEventListener('change', filterBikes);
        document.getElementById('typeFilter').addEventListener('change', filterBikes);
        document.getElementById('resetFilters').addEventListener('click', resetFilters);
    } catch (err) {
        console.error("Failed to load filters", err);
    }
}

function populateDropdown(elementId, options) {
    const dropdown = document.getElementById(elementId);
    dropdown.innerHTML = '<option value="">All</option>';

    options.forEach(option => {
        const opt = document.createElement('option');
        opt.value = option;
        opt.textContent = option;
        dropdown.appendChild(opt);
    });
}

// Reset all filters
function resetFilters() {
    document.getElementById('brandFilter').value = '';
    document.getElementById('typeFilter').value = '';
    renderBikes(allBikes); // Show all bikes again
}

async function loadAndDisplayBikes() {
    try {
        bikesDiv.innerHTML = `
            <div class="col-12 text-center py-5">
                <div class="spinner-border text-primary" style="width: 3rem; height: 3rem;" role="status">
                    <span class="visually-hidden">Loading...</span>
                </div>
                <p class="mt-3 text-muted">Loading bike collection...</p>
            </div>
        `;
        allBikes = await fetchBikes();
        renderBikes(allBikes);
        await initializeFilters()
    } catch (error) {
        console.error("Error:", error);
        bikesDiv.innerHTML = `
            <div class="col-12">
                <div class="alert alert-danger text-center" role="alert">
                    <i class="bi bi-exclamation-triangle-fill me-2"></i>
                    Failed to load bikes. Please try again later.
                </div>
            </div>
        `;
    }
}



// Initialize
document.addEventListener('DOMContentLoaded', loadAndDisplayBikes);