import {token, header} from './util/csrf.js'

document.addEventListener('DOMContentLoaded', () => {
    const editBtn = document.getElementById('editProfileNavbarBtn');
    if (!editBtn) return;

    editBtn.addEventListener('click', async () => {
        // Get profile id from meta tag
        const profileId = document.querySelector('meta[name="profile-id"]').content;

        try {
            const response = await fetch(`/api/profiles/${profileId}`, {
                headers: {
                    "Accept": "application/json"
                }
            });
            if (response.ok) {
                const profile = await response.json();
                document.getElementById('email').value = profile.email;
                document.getElementById('firstName').value = profile.firstName;
                document.getElementById('lastName').value = profile.lastName;

                // Show modal
                const editModal = new bootstrap.Modal(document.getElementById('editProfileModal'));
                editModal.show();

                // Handle update
                document.getElementById('updateProfileBtn').onclick = async function () {
                    const updatedProfile = {
                        email: document.getElementById('email').value,
                        firstName: document.getElementById('firstName').value,
                        lastName: document.getElementById('lastName').value
                    };

                    const patchResp = await fetch(`/api/profiles/${profileId}`, {
                        method: 'PATCH',
                        headers: {
                            'Content-Type': 'application/json',
                            [header]: token
                        },
                        body: JSON.stringify(updatedProfile)
                    });

                    if (patchResp.ok) {
                        alert('Profile updated successfully!');
                        editModal.hide();
                        // Optional: reload page or update UI here
                    } else {
                        const error = await patchResp.json();
                        alert(`Error: ${error.message}`);
                    }
                };
            } else {
                alert("Failed to fetch profile info.");
            }
        } catch (error) {
            alert("Error fetching profile info: " + error);
            console.error(error);
        }
    });
});
