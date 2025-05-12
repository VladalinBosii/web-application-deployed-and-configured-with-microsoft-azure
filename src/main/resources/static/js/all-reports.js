window.onload = async function() {
    try {
        const response = await fetch("/api/tests/all");
        if (!response.ok) throw new Error("Failed to fetch test data");

        const tests = await response.json();
        const container = document.getElementById("testTableContainer");

        if (tests.length === 0) {
            container.innerHTML = `<p class='no-tests-message'><i class="bi bi-info-circle"></i> No tests found.</p>`;
            return;
        }

        let html = `<div class="data-dashboard-responsive-table">
          <table class="table data-dashboard-table data-dashboard-table-hover">
            <thead>
              <tr>
                <th>Test ID</th>
                <th>Technician</th>
                <th>Customer</th>
                <th>Bike Model</th>
                <th>Workshop</th>
                <th>Date</th>
                <th class="action-cell">Actions</th>
              </tr>
            </thead>
            <tbody>`;

        for (const test of tests) {
            html += `<tr>
              <td data-label="Test ID">${test.testId}</td>
              <td data-label="Technician">${test.technicianName}</td>
              <td data-label="Customer">${test.customerName}</td>
              <td data-label="Bike Model">${test.bikeModel}</td>
              <td data-label="Workshop">${test.workshop}</td>
              <td data-label="Date">${test.savedAt.replace('T', ' ').substring(0, 19)}</td>
              <td class="action-cell">
                <div class="action-buttons">
                    <a class="data-dashboard-btn-primary data-dashboard-btn-table" href="/report?testId=${test.testId}">
                        <i class="bi bi-eye-fill"></i> View
                    </a>
                    <a class="data-dashboard-btn-primary data-dashboard-btn-table" href="/visual-report?testId=${test.testId}">
                        <i class="bi bi-eye-fill"></i> Visual
                    </a>
                </div>
              </td>
            </tr>`;
        }

        html += "</tbody></table></div>";
        container.innerHTML = html;
    } catch (err) {
        console.error(err);
        document.getElementById("testTableContainer").innerHTML =
            `<p class='error-message'><i class="bi bi-exclamation-triangle"></i> Error loading tests. Please try again later.</p>`;
    }
};