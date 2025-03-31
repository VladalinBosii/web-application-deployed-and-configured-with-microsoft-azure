import {token, header} from './util/csrf.js'
// registration-requests.js
export function initializeRegistrationRequests() {
    const requestsModal = document.getElementById('registrationRequestsModal');

    if (requestsModal) {
        requestsModal.addEventListener('show.bs.modal', async () => {
            const loading = document.getElementById('requestsLoading');
            const list = document.getElementById('requestsList');

            try {
                loading.style.display = 'block';
                list.style.display = 'none';

                const response = await fetch('/api/registration-requests/pending');
                const requests = await response.json();

                list.innerHTML = requests.map(request => `
                    <div class="list-group-item d-flex justify-content-between align-items-center" data-request-id="${request.id}">
                        <div>
                            <h6>${request.firstName} ${request.lastName}</h6>
                            <small>Email: ${request.email}</small><br>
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
                `).join('');

                loading.style.display = 'none';
                list.style.display = 'block';
            } catch (error) {
                console.error('Error loading requests:', error);
                loading.innerHTML = '<div class="text-danger">Error loading requests</div>';
            }
        });

        // Handle approve/reject clicks using event delegation
        document.getElementById('requestsList').addEventListener('click', async (event) => {
            const listItem = event.target.closest('.list-group-item');
            if (!listItem) return;

            const requestId = listItem.dataset.requestId;
            const isApprove = event.target.closest('.approve-btn');
            const isReject = event.target.closest('.reject-btn');

            try {
                if (isApprove || isReject) {
                    const action = isApprove ? 'approve' : 'reject';
                    const response = await fetch(`/api/registration-requests/${requestId}/${action}`, {
                        method: 'POST',
                        headers: {
                            [header]: token
                        }
                    });

                    if (response.ok) {
                        listItem.remove();
                    }
                }
            } catch (error) {
                console.error('Error handling request:', error);
            }
        });
    }
}