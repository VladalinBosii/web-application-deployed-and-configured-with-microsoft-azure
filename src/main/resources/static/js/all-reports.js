window.onload = async function() {
    try {
        const response = await fetch("/api/test-overview");
        if (!response.ok) throw new Error("Failed to fetch test data");

        const tests = await response.json();
        const container = document.getElementById("testTableContainer");

        if (tests.length === 0) {
            container.innerHTML = "<p class='text-center'>No tests found.</p>";
            return;
        }

        let html = `<table class="table table-bordered">
            <thead class="table-dark">
                <tr>
                    <th>Test ID</th>
                    <th>Technician</th>
                    <th>Customer</th>
                    <th>Bike Model</th>
                    <th>Workshop</th>
                    <th>Date</th>
                    <th>See Report Details</th>
                </tr>
            </thead>
            <tbody>`;

        for (const test of tests) {
            html += `<tr>
        <td>${test.testId}</td>
        <td>${test.technicianName}</td>
        <td>${test.customerName}</td>
        <td>${test.bikeModel}</td>
        <td>${test.workshop}</td>
        <td>${test.savedAt.replace('T', ' ').substring(0, 19)}</td>
        <td>
            <a class="btn btn-sm btn-primary" href="/auto-report?testId=${test.testId}">
                See Report
            </a>
        </td>
    </tr>`;
        }


        html += "</tbody></table>";
        container.innerHTML = html;
    } catch (err) {
        console.error(err);
        document.getElementById("testTableContainer").innerHTML = "<p class='text-danger'>Error loading tests.</p>";
    }
};

