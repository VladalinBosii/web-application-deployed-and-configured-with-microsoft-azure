document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("bikeOwnerForm");
    const messageDiv = document.getElementById("message");
    const submitButton = document.getElementById("submitButton");

    form.addEventListener("submit", async function (event) {
        event.preventDefault();
        submitButton.disabled = true;
        submitButton.innerText = "Creating...";

        // Collect form data
        const bikeOwnerData = {
            firstName: document.getElementById("firstName").value,
            lastName: document.getElementById("lastName").value,
            email: document.getElementById("email").value,
        };

        try {
            const response = await fetch("/api/bikeOwners", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(bikeOwnerData)
            });

            if (response.ok) {
                form.reset();
                showMessage("Bike owner account created successfully!", "success");
            } else {
                showMessage("Error creating account. Please try again.", "danger");
            }
        } catch (error) {
            showMessage("Server error. Please try later.", "danger");
        }

        submitButton.disabled = false;
        submitButton.innerText = "Create Account";
    });

    function showMessage(text, type) {
        messageDiv.className = `alert alert-${type}`;
        messageDiv.innerText = text;
        messageDiv.classList.remove("d-none");
    }
});
