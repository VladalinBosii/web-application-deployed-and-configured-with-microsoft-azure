    const checkboxes = document.querySelectorAll('input[type="checkbox"]');
    const proceedBtn = document.getElementById('proceedBtn');

    function updateProceedButton() {
    const allChecked = Array.from(checkboxes).every(checkbox => checkbox.checked);
    proceedBtn.disabled = !allChecked;
}

    checkboxes.forEach(checkbox => {
    checkbox.addEventListener('change', updateProceedButton);
});

    document.getElementById('checklistForm').addEventListener('submit', (e) => {
    e.preventDefault();
    if (Array.from(checkboxes).every(checkbox => checkbox.checked)) {
    // Replace with actual navigation
    window.location.href = '/next-page';
}
});
