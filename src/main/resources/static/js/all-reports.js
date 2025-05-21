let token = '';
let header = '';

document.addEventListener('DOMContentLoaded', () => {
    token = document.querySelector('meta[name="_csrf"]')?.content || '';
    header = document.querySelector('meta[name="_csrf_header"]')?.content || '';
});
;

window.onload = async function() {
    try {
        const response = await fetch("/api/tests/all");
        if (!response.ok) throw new Error("Failed to fetch test data");
        const tests = await response.json();
        const container = document.getElementById("testTableContainer");

        if (tests.length === 0) {
            container.innerHTML = `<p class='no-tests-message'>
        <i class="bi bi-info-circle"></i> No tests found.</p>`;
            return;
        }

        // build table rows WITHOUT the Notify button
        let html = `<div class="data-dashboard-responsive-table">
      <table class="table data-dashboard-table data-dashboard-table-hover">
        <thead>
          <tr>
            <th>Test ID</th><th>Technician</th><th>Customer</th>
            <th>Bike Model</th><th>Workshop</th><th>Date</th>
            <th class="action-cell">Actions</th>
          </tr>
        </thead>
        <tbody>`;

        for (const test of tests) {
            html += `<tr data-test-id="${test.testId}">
        <td data-label="Test ID">${test.testId}</td>
        <td data-label="Technician">${test.technicianName}</td>
        <td data-label="Customer">${test.customerName}</td>
        <td data-label="Bike Model">${test.bikeModel}</td>
        <td data-label="Workshop">${test.workshop}</td>
        <td data-label="Date">${test.savedAt.replace('T',' ').substring(0,19)}</td>
        <td class="action-cell">
          <a class="data-dashboard-btn-primary data-dashboard-btn-table"
             href="/report?testId=${encodeURIComponent(test.testId)}">
            <i class="bi bi-eye-fill"></i> View
          </a>
          <a class="data-dashboard-btn-primary data-dashboard-btn-table"
             href="/visual-report?testId=${encodeURIComponent(test.testId)}">
            <i class="bi bi-graph-down"></i> Visual
          </a>
        </td>
      </tr>`;
        }

        html += `</tbody></table></div>`;
        container.innerHTML = html;

        // now clone the template into each row that needs a Notify button
        const tpl = document.getElementById('notifyBtnTpl');
        if (tpl) {
            document
                .querySelectorAll('#testTableContainer tbody tr[data-test-id]')
                .forEach(row => {
                    const testId = row.dataset.testId;
                    const btn = tpl.content.firstElementChild.cloneNode(true);
                    btn.dataset.testId = testId;
                    row.querySelector('.action-cell').appendChild(btn);
                });
        }

        // then wire up the click listener exactly as before
        container.addEventListener('click', async e => {
            const btn = e.target.closest('.notify-btn');
            if (!btn) return;

            e.preventDefault();
            const testId = btn.dataset.testId;
            btn.disabled = true;
            btn.innerHTML = `Notifying <span class="spinner-border spinner-border-sm"></span>`;

            try {
                const resp = await fetch(
                    `/api/notifyUser/${encodeURIComponent(testId)}`,
                    {
                        method: 'POST',
                        headers: {
                            "Content-Type": "application/json",
                            [header]: token
                        }
                    }
                );

                if (resp.ok) {
                    btn.innerHTML = '✅ Notified';
                } else if (resp.status === 429) {
                    const msg = await resp.text();
                    alert('⏱ Too many requests:\n' + msg);
                    btn.disabled = false;
                    btn.innerHTML = `<i class="bi bi-envelope-fill"></i> Notify`;
                } else {
                    throw new Error(`Status ${resp.status}`);
                }
            } catch (err) {
                console.error(err);
                alert('❌ Error sending email.');
                btn.disabled = false;
                btn.innerHTML = `<i class="bi bi-envelope-fill"></i> Notify`;
            }
        });

    } catch (err) {
        console.error(err);
        document.getElementById("testTableContainer").innerHTML =
            `<p class='error-message'>
        <i class="bi bi-exclamation-triangle"></i> 
        Error loading tests. Please try again later.</p>`;
    }
};
