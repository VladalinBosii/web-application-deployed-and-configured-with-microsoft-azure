let allErrors = [];  // Store all errors

document.addEventListener('DOMContentLoaded', () => {
    fetchErrors();

    const filterSelect = document.getElementById('errorFilter');
    filterSelect.addEventListener('change', () => {
        renderErrors(filterSelect.value);
    });
});

async function fetchErrors() {
    try {
        const response = await fetch('/api/errors');
        if (!response.ok) {
            console.error('Failed to fetch errors:', response.statusText);
            return;
        }
        allErrors = await response.json();
        renderErrors("ALL");
    } catch (error) {
        console.error('Error fetching errors:', error);
    }
}

function renderErrors(filter) {
    const tbody = document.getElementById('errorsTableBody');
    tbody.innerHTML = "";

    const filtered = allErrors.filter(err => filter === "ALL" || err.type === filter);

    filtered.forEach(err => {
        const row = `<tr>
            <td>${err.id}</td>
            <td>${err.type}</td>
            <td>${err.errorCode}</td>
            <td>${err.message}</td>
            <td>${err.timestamp}</td>
        </tr>`;
        tbody.innerHTML += row;
    });
}
