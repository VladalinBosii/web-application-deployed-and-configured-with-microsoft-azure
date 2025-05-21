let token = '';
let header = '';

document.addEventListener('DOMContentLoaded', () => {
    token = document.querySelector('meta[name="_csrf"]')?.content || '';
    header = document.querySelector('meta[name="_csrf_header"]')?.content || '';
});


export function initializeAdminRegistrationRequests() {
    const requestsModal = document.getElementById('adminRegistrationRequestsModal');
    const requestsList = document.getElementById('adminRequestsList');
    const requestsLoading = document.getElementById('adminRequestsLoading');

    // Create the modal if it doesn't exist in the HTML
    if (!requestsModal) {
        createAdminRequestsModal();
    }

    async function fetchBikeShops() {
        try {
            const response = await fetch("/api/bike-shops/list", {
                headers: { "Accept": "application/json" }
            });

            if (!response.ok) {
                throw new Error('Failed to fetch bike shops');
            }

            const data = await response.json();
            return data;
        } catch (error) {
            console.error("Error fetching bike shops:", error);
            throw new Error(`Failed to load bike shops: ${error.message}`);
        }
    }
    let status_code
    async function fetchAdminRegistrationRequests() {
        try {
            const response = await fetch("/api/profile-requests/admin", {
                headers: { "Accept": "application/json" }
            });

            status_code=response.status;

            const responseText = await response.text();
            if (!responseText) {
                throw new Error('Server returned empty response');
            }

            const data = JSON.parse(responseText);

            if (!Array.isArray(data)) {
                throw new Error('Invalid data format: expected array');
            }
            return data;
        } catch (error) {
            if (status_code===204){
                throw new Error('No requests pending!')
            } else {
                console.error("Fetch error:", error);
                throw new Error(`Failed to load requests: ${error.message}`);
            }
        }
    }

    function renderRequestItem(request, bikeShops) {
        return `
            <div class="list-group-item" data-request-id="${request.id}" data-profile-id="${request.profileId}">
                <div class="d-flex justify-content-between align-items-center mb-2">
                    <div id="${request.profileId}">
                        <h6>${request.firstName || ''} ${request.lastName || ''}</h6>
                        <small>Email: ${request.email || 'N/A'}</small><br>
                        <small>Request Date: ${
            request.date ? new Date(request.date).toLocaleDateString() : 'Unknown date'
        }</small>
                    </div>
                    <div>
                        <button class="btn btn-success btn-sm me-2 approve-btn">
                            <i class="bi bi-check-circle"></i> Approve
                        </button>
                        <button class="btn btn-danger btn-sm reject-btn">
                            <i class="bi bi-x-circle"></i> Reject
                        </button>
                    </div>
                </div>
                <div class="bike-shop-selector mt-2">
                    <label class="form-label">Assign to Bike Shop:</label>
                    <select class="form-select form-select-sm bike-shop-dropdown">
                        ${bikeShops.map(shop =>
            `<option value="${shop.id}">${shop.name}</option>`
        ).join('')}
                    </select>
                </div>
            </div>
        `;
    }

    async function handleRequestAction(requestId, profileId, action) {
        try {
            const listItem = document.querySelector(`[data-request-id="${requestId}"]`);
            if (!listItem) return;

            const buttons = listItem.querySelectorAll('button');
            buttons.forEach(btn => {
                btn.innerHTML = '<span class="spinner-border spinner-border-sm" role="status"></span>';
                btn.disabled = true;
            });

            if (action === 'reject') {
                // Handle rejection
                const response = await fetch(`/api/profile-requests/${profileId}/reject`, {
                    method: 'DELETE',
                    headers: {
                        'Content-Type': 'application/json',
                        [header]: token
                    }
                });

                if (!response.ok) {
                    throw new Error('Failed to reject request');
                }

                listItem.remove();
                showAlert('Request rejected successfully!', 'warning');
            } else {
                // Handle approval with bike shop assignment
                const dropdown = listItem.querySelector('.bike-shop-dropdown');
                const bikeShopId = dropdown ? dropdown.value : null;

                if (!bikeShopId) {
                    throw new Error('Please select a bike shop');
                }

                // First approve the request
                const approveResponse = await fetch(`/api/profile-requests/${requestId}/approve`, {
                    method: 'DELETE',
                    headers: {
                        'Content-Type': 'application/json',
                        [header]: token
                    }
                });

                if (!approveResponse.ok) {
                    throw new Error('Failed to approve request');
                }

                // Then update the admin with the bike shop
                const updateData = {
                    email: listItem.querySelector('small').textContent.replace('Email: ', ''),
                    firstName: listItem.querySelector('h6').textContent.split(' ')[0],
                    lastName: listItem.querySelector('h6').textContent.split(' ')[1] || '',
                    bikeShopId: bikeShopId
                };

                const updateResponse = await fetch(`/api/admins/${profileId}`, {
                    method: 'PATCH',
                    headers: {
                        'Content-Type': 'application/json',
                        [header]: token
                    },
                    body: JSON.stringify(updateData)
                });

                if (!updateResponse.ok) {
                    throw new Error('Failed to assign bike shop to admin');
                }

                listItem.remove();
                showAlert('Admin approved and assigned to bike shop successfully!', 'success');
            }

        } catch (error) {
            console.error('Error handling request:', error);
            showAlert(error.message, 'danger');

            // Reset button state
            const listItem = document.querySelector(`[data-request-id="${requestId}"]`);
            if (listItem) {
                const buttons = listItem.querySelectorAll('button');
                buttons.forEach(btn => {
                    btn.innerHTML = btn.classList.contains('approve-btn')
                        ? '<i class="bi bi-check-circle"></i> Approve'
                        : '<i class="bi bi-x-circle"></i> Reject';
                    btn.disabled = false;
                });
            }
        }
    }

    function showAlert(message, type) {
        const alert = document.createElement('div');
        alert.className = `alert alert-${type} alert-dismissible fade show mt-3`;
        alert.innerHTML = `
            ${message}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        `;
        requestsList.prepend(alert);

        setTimeout(() => {
            alert.remove();
        }, 5000);
    }

    async function loadAndDisplayRequests() {
        try {
            requestsLoading.innerHTML = '<div class="spinner-border" role="status"></div>';
            requestsLoading.style.display = 'block';
            requestsList.style.display = 'none';

            // Fetch both requests and bike shops in parallel
            const [requests, bikeShops] = await Promise.all([
                fetchAdminRegistrationRequests(),
                fetchBikeShops()
            ]);

            if (requests.length === 0) {
                requestsList.innerHTML = `
                    <div class="alert alert-info">
                        No pending admin registration requests
                    </div>
                `;
            } else {
                requestsList.innerHTML = requests.map(request =>
                    renderRequestItem(request, bikeShops)
                ).join('');
            }

            requestsLoading.style.display = 'none';
            requestsList.style.display = 'block';

        } catch (error) {
            console.error("Loading error:", error);
            requestsLoading.innerHTML = `
                <div class="alert alert-danger">
                    ${error.message}<br>
                    <small>Check server connection and try refreshing</small>
                </div>
            `;
            requestsLoading.style.display = 'block';
            requestsList.style.display = 'none';
        }
    }

    function handleListClick(event) {
        const button = event.target.closest('button');
        if (!button) return;

        const listItem = event.target.closest('.list-group-item');
        if (!listItem) return;

        const requestId = listItem.dataset.requestId;
        const profileId = listItem.dataset.profileId;

        const action = button.classList.contains('approve-btn') ? 'approve' : 'reject';
        handleRequestAction(requestId, profileId, action);
    }

    function createAdminRequestsModal() {
        const modalHTML = `
            <div class="modal fade" id="adminRegistrationRequestsModal" tabindex="-1" aria-labelledby="adminRegistrationRequestsModalLabel" aria-hidden="true">
                <div class="modal-dialog modal-lg">
                    <div class="modal-content">
                        <div class="modal-header">
                            <h5 class="modal-title" id="adminRegistrationRequestsModalLabel">Admin Registration Requests</h5>
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                        </div>
                        <div class="modal-body">
                            <div id="adminRequestsLoading" class="text-center">
                                <div class="spinner-border" role="status">
                                    <span class="visually-hidden">Loading...</span>
                                </div>
                            </div>
                            <div id="adminRequestsList" class="list-group" style="display: none;">
                                <!-- Requests will be populated here dynamically -->
                            </div>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                        </div>
                    </div>
                </div>
            </div>
        `;

        document.body.insertAdjacentHTML('beforeend', modalHTML);
    }

    // Initialize modal functionality
    const modal = document.getElementById('adminRegistrationRequestsModal');
    if (modal) {
        modal.addEventListener('show.bs.modal', loadAndDisplayRequests);
        requestsList.addEventListener('click', handleListClick);
    }

    // Initial load if modal is already open
    if (modal?.classList.contains('show')) {
        loadAndDisplayRequests();
    }
}

document.addEventListener('DOMContentLoaded', initializeAdminRegistrationRequests);