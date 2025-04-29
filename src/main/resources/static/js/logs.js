async function fetchLogs() {
    const response = await fetch("/api/logs", {
        headers: {
            "Accept": "application/json"
        }
    });

    if (response.status === 200) {
        const logs = await response.json();
        const tableBody = document.getElementById('logsTableBody');
        tableBody.innerHTML = ''; // Clear existing rows

        // Populate the table with logs
        logs.forEach(log => {
            const row = document.createElement('tr');
            row.innerHTML = `
            <td>${log.id}</td>
            <td>${log.email}</td>
            <td>${log.message}</td>
            <td>${log.statusCode ?? ''}</td>
            <td>${new Date(log.timestamp).toLocaleString()}</td>
          `;
            tableBody.appendChild(row);
        });
    } else {
        console.error("Failed to fetch logs:", response.statusText);
    }
}

// Fetch logs when the page loads
document.addEventListener('DOMContentLoaded', fetchLogs);