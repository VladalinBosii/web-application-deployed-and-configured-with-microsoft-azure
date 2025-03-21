    const checkboxes = document.querySelectorAll('input[type="checkbox"]');
    const proceedBtn = document.getElementById('proceedBtn');

    const urlParams = new URLSearchParams(window.location.search);
    const bikeId = urlParams.get("bikeId");

    function updateProceedButton() {
    const allChecked = Array.from(checkboxes).every(checkbox => checkbox.checked);
    proceedBtn.disabled = !allChecked;
}

    checkboxes.forEach(checkbox => {
    checkbox.addEventListener('change', updateProceedButton);
});

    document.getElementById('checklistForm').addEventListener('submit', (e) => {
        e.preventDefault();

        if (!bikeId) {
            alert("Bike not selected. Returning to selection.");
            window.location.href = "/bike-choice";
            return;
        }

        if (Array.from(checkboxes).every(checkbox => checkbox.checked)) {
            window.location.href = `/test-run?bikeId=${bikeId}`;
        } else {
            alert("Please confirm all safety checks.");
        }
});
