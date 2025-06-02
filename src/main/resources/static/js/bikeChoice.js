import {token, header} from './util/csrf.js'

// DOM Elements
const bikesDiv = document.getElementById('bikes');
const bikeModelSelect = document.getElementById('bikeModel');
const bikeOwnerSelect = document.getElementById('bikeOwner');
const createBikeForm = document.getElementById('createBikeForm');
const createBikeBtn = document.getElementById('createBikeBtn');
const createBikeModal = document.getElementById('createBikeModal');

// API Endpoints
const API_ENDPOINTS = {
    BIKES: '/api/bikes',
    MODELS: '/api/bike-model',
    OWNERS: '/api/bikeOwners'
};

// State
let appState = {
    bikes: [],
    models: [],
    owners: []
};

// Utility Functions
const showLoading = (element) => {
    element.innerHTML = '<div class="col-12 text-center"><div class="spinner-border" role="status"></div></div>';
};

const showError = (element, message = 'Failed to load data. Please try again later.') => {
    element.innerHTML = `
        <div class="col-12">
            <div class="alert alert-danger" role="alert">
                ${message}
            </div>
        </div>
    `;
};

const formatDate = (dateString) => {
    return new Date(dateString).toLocaleDateString();
};

// API Functions
async function fetchData(endpoint) {
    try {
        const response = await fetch(endpoint, {
            headers: { "Accept": "application/json" }
        });

        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        return await response.json();
    } catch (error) {
        console.error(`Error fetching data from ${endpoint}:`, error);
        throw error;
    }
}

async function fetchAllData() {
    try {
        const [bikes, models, owners] = await Promise.all([
            fetchData(API_ENDPOINTS.BIKES),
            fetchData(API_ENDPOINTS.MODELS),
            fetchData(API_ENDPOINTS.OWNERS)
        ]);

        return { bikes, models, owners };
    } catch (error) {
        console.error("Error fetching initial data:", error);
        throw error;
    }
}

async function postBike(bikeData) {
    try {
        const response = await fetch(API_ENDPOINTS.BIKES, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' , [header]: token},
            body: JSON.stringify(bikeData)
        });
        if (!response.ok) {
            const errorData = await response.json();
            // If it's a validation error response, return it for handling
            if (response.status === 400 && typeof errorData === 'object') {
                return { success: false, validationErrors: errorData };
            }
            throw new Error(errorData.message || 'Failed to create bike');
        }

        return { success: true, data: await response.json() };
    } catch (error) {
        console.error('Error creating bike:', error);
        throw error;
    }
}

// DOM Manipulation Functions
function populateSelect(selectElement, items, valueProp, labelFn) {
    selectElement.innerHTML = items.map(item =>
        `<option value="${item[valueProp]}">${labelFn(item)}</option>`
    ).join('');
}

function renderBikes(bikes) {
    if (bikes.length === 0) {
        bikesDiv.innerHTML = `
            <div class="col-12">
                <div class="alert alert-info" role="alert">
                    No bikes found. Add a new bike to get started.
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
                        <strong>Production Date:</strong> ${formatDate(bike.productionDate)}<br>
                        <strong>Owner:</strong> ${bike.ownerFirstName} ${bike.ownerLastName}
                    </p>
                    <div class="mt-auto">
                        <a href="/safety-check?bikeId=${bike.id}" class="btn btn-primary-custom">Test Bike</a>
                    </div>
                </div>
            </div>
        </div>
    `).join('');
}

// Main Functions
async function initializeApp() {
    try {
        showLoading(bikesDiv);

        const data = await fetchAllData();
        appState = { ...appState, ...data };

        populateSelect(
            bikeModelSelect,
            appState.models,
            'id',
            model => `${model.brand} ${model.type}`
        );

        populateSelect(
            bikeOwnerSelect,
            appState.owners,
            'id',
            owner => `${owner.firstName} ${owner.lastName}`
        );

        renderBikes(appState.bikes);
    } catch (error) {
        showError(bikesDiv);
    }
}

async function handleCreateBike(event) {
    event.preventDefault();

    if (!createBikeForm.checkValidity()) {
        createBikeForm.classList.add('was-validated');
        return;
    }

    const newBike = {
        chassisNumber: document.getElementById('chassisNumber').value,
        productionDate: document.getElementById('productionDate').value,
        mileage: parseFloat(document.getElementById('mileage').value),
        accuCapacity: parseFloat(document.getElementById('accuCapacity').value),
        modelId: parseInt(bikeModelSelect.value),
        ownerId: parseInt(bikeOwnerSelect.value)
    };

    createBikeBtn.disabled = true;
    createBikeBtn.innerHTML = '<span class="spinner-border spinner-border-sm" role="status" aria-hidden="true"></span> Creating...';

    try {
        const result = await postBike(newBike);

        if (!result.success) {
            showValidationErrors(result.validationErrors);
            return;
        }

        // Success path
        const data = await fetchAllData();
        appState = { ...appState, ...data };
        renderBikes(appState.bikes);
        createBikeForm.reset();
        createBikeForm.classList.remove('was-validated');
        bootstrap.Modal.getInstance(createBikeModal).hide();
        showMessage('success', 'Successful', 'Bike created successfully');
    }  catch (error) {
        showMessage('error','Danger','Invalid data. Make sure all data is valid');
    } finally {
        createBikeBtn.disabled = false;
        createBikeBtn.innerHTML = 'Create';
    }
}

function showMessage(icon='error',title,message) {
    Swal.fire({
        icon: icon,
        title: title,
        text: message
    });

}

function showValidationErrors(errors) {
    // Clear previous errors
    createBikeForm.querySelectorAll('.is-invalid').forEach(el => el.classList.remove('is-invalid'));
    createBikeForm.querySelectorAll('.invalid-feedback').forEach(el => el.remove());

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

// Event Listeners
function setupEventListeners() {
    // Modal show event
    if (createBikeModal) {
        createBikeModal.addEventListener('show.bs.modal', () => {
            // Refresh models and owners when modal opens
            fetchData(API_ENDPOINTS.MODELS)
                .then(models => {
                    appState.models = models;
                    populateSelect(
                        bikeModelSelect,
                        models,
                        'id',
                        model => `${model.brand} ${model.type}`
                    );
                })
                .catch(console.error);

            fetchData(API_ENDPOINTS.OWNERS)
                .then(owners => {
                    appState.owners = owners;
                    populateSelect(
                        bikeOwnerSelect,
                        owners,
                        'id',
                        owner => `${owner.firstName} ${owner.lastName}`
                    );
                })
                .catch(console.error);
        });
    }

    // Form submission
    if (createBikeBtn) {
        createBikeBtn.addEventListener('click', handleCreateBike);
    }
}

// Initialize App
document.addEventListener('DOMContentLoaded', () => {
    setupEventListeners();
    initializeApp();
});