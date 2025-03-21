
    async function loadShopDetails() {
    const urlParams = new URLSearchParams(window.location.search);
    const shopId = urlParams.get('id');

    try {
    const response = await fetch(`/api/bike-shops/${shopId}`);
    if (!response.ok) throw new Error('Shop not found');
    const shop = await response.json();

    // Update header
    document.getElementById('shopName').textContent = shop.name;
    document.getElementById('shopLocation').textContent =
    `${shop.city}, ${shop.country}`;

    // Populate admins
    populateTable('adminsTable', shop.admins, admin => `
          <td>${admin.name}</td>
          <td>${admin.email}</td>
          <td>${admin.phone || 'N/A'}</td>
        `);

    // Populate technicians
    populateTable('techniciansTable', shop.technicians, tech => `
          <td>${tech.name}</td>
          <td>${tech.specialization}</td>
          <td>${tech.experience} years</td>
        `);

    // Populate test benches
    populateTable('testBenchesTable', shop.testBenches, bench => `
          <td>${bench.model}</td>
          <td>
            <span class="status-badge ${bench.status === 'Active' ? 'bg-success' : 'bg-danger'}">
              ${bench.status}
            </span>
          </td>
          <td>${new Date(bench.lastMaintenance).toLocaleDateString()}</td>
        `);

} catch (error) {
    console.error('Error loading shop details:', error);
    alert('Failed to load shop details');
    window.location.href = '/bike-shops.html';
}
}

    function populateTable(tableId, items, rowCallback) {
    const tbody = document.querySelector(`#${tableId} tbody`);
    tbody.innerHTML = items.length > 0
    ? items.map(item => `<tr>${rowCallback(item)}</tr>`).join('')
    : `<tr><td colspan="3" class="text-center">No data available</td></tr>`;
}

    document.addEventListener('DOMContentLoaded', loadShopDetails);
