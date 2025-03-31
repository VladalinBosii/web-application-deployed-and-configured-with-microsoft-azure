export function initializeRegistrationRequests() {
    const requestsModal = document.getElementById('registrationRequestsModal');
    const requestsList = document.getElementById('requestsList');
    const requestsLoading = document.getElementById('requestsLoading');

    async function fetchRegistrationRequests() {
        try {
            const response = await fetch("/api/profile-requests/technician", {
                headers: { "Accept": "application/json" }
            });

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
            console.error("Fetch error:", error);
            throw new Error(`Failed to load requests: ${error.message}`);
        }
    }

    function renderRequestItem(request) {
        return `
            <div class="list-group-item d-flex justify-content-between align-items-center" 
                 data-request-id="${request.id}" data-profile-id="${request.profileId}" >
                <div id="${request.profileId}">
                    <h6>${request.firstName || ''} ${request.lastName || ''}</h6>
                    <small>Email: ${request.email || 'N/A'}</small><br>
                    <small>Request Date: ${
            request.date ? new Date(request.date).toLocaleDateString() : 'Unknown date'
        }</small>
                </div>
                <div>
                    <button class="btn btn-success btn-sm me-2 approve-btn">
                        <i class="bi bi-check-circle"></i>
                    </button>
                    <button class="btn btn-danger btn-sm reject-btn">
                        <i class="bi bi-x-circle"></i>
                    </button>
                </div>
            </div>
        `;
    }

    async function handleRequestAction(requestId, action) {
        try {
            // Show processing indicator
            const buttons = document.querySelectorAll(`[data-request-id="${requestId}"] button`);
            buttons.forEach(btn => {
                btn.innerHTML = '<span class="spinner-border spinner-border-sm" role="status"></span>';
                btn.disabled = true;
            });

            let response;
            if (action === 'reject') {
                response = await fetch(`/api/profile-requests/${requestId}/reject`, {
                    method: 'DELETE',
                    headers: {
                        'Content-Type': 'application/json',
                    }
                });
            } else {
                // Keep existing approve logic
                response = await fetch(`/api/profile-requests/${requestId}/approve`, {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    }
                });
            }

            if (!response.ok) {
                const errorData = await response.json().catch(() => ({ message: 'Unknown error' }));
                throw new Error(errorData.message || `Failed to ${action} request`);
            }

            // Remove the request item from the list
            const item = document.querySelector(`[data-request-id="${requestId}"]`);
            if (item) {
                item.remove();

                // Show temporary success message
                const successAlert = document.createElement('div');
                successAlert.className = `alert alert-${action === 'approve' ? 'success' : 'warning'} alert-dismissible fade show mt-3`;
                successAlert.innerHTML = `
                Request ${action}d successfully!
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            `;
                requestsList.prepend(successAlert);
            }

        } catch (error) {
            console.error('Error handling request:', error);

            // Show error message
            const errorAlert = document.createElement('div');
            errorAlert.className = 'alert alert-danger alert-dismissible fade show mt-3';
            errorAlert.innerHTML = `
            ${error.message}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        `;
            requestsList.prepend(errorAlert);

            // Reset button state
            const buttons = document.querySelectorAll(`[data-request-id="${requestId}"] button`);
            buttons.forEach(btn => {
                btn.innerHTML = btn.classList.contains('approve-btn')
                    ? '<i class="bi bi-check-circle"></i>'
                    : '<i class="bi bi-x-circle"></i>';
                btn.disabled = false;
            });
        }
    }

    async function loadAndDisplayRequests() {
        try {
            requestsLoading.innerHTML = '<div class="spinner-border" role="status"></div>';
            requestsLoading.style.display = 'block';
            requestsList.style.display = 'none';

            const requests = await fetchRegistrationRequests();

            if (requests.length === 0) {
                requestsList.innerHTML = `
                    <div class="alert alert-info">
                        No pending registration requests
                    </div>
                `;
            } else {
                requestsList.innerHTML = requests.map(renderRequestItem).join('');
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
        const listItem = event.target.closest('.list-group-item');
        const button = event.target.closest('button');

        if (!listItem || !button) return;

        const requestData = {
            requestId: listItem.dataset.requestId,
            profileId: listItem.dataset.profileId
        };

        const action = button.classList.contains('approve-btn') ? 'approve' : 'reject';
        const idToUse = action === 'approve' ? requestData.requestId : requestData.profileId;
        alert(idToUse);

        handleRequestAction(idToUse, action);
    }

    // Initialize modal functionality
    if (requestsModal) {
        requestsModal.addEventListener('show.bs.modal', loadAndDisplayRequests);
        requestsList.addEventListener('click', handleListClick);
    }

    // Initial load if modal is already open
    if (requestsModal?.classList.contains('show')) {
        loadAndDisplayRequests();
    }
}

// Initialize when DOM is ready
document.addEventListener('DOMContentLoaded', initializeRegistrationRequests);