import {token, header} from './util/csrf.js';


const testTableContainer = document.getElementById('testTableContainer');
let allTests = [];

// Fetch tests data
async function fetchTests() {
    try {
        const response = await fetch("/api/tests/all", {
            headers: { "Accept": "application/json" }
        });

        if (!response.ok) {
            throw new Error('Failed to fetch tests data');
        }

        return await response.json();
    } catch (error) {
        console.error("Error fetching tests:", error);
        throw error;
    }
}

// Render test table
function renderTests(tests) {
    if (tests.length === 0) {
        testTableContainer.innerHTML = `
            <p class='no-tests-message'>
                <i class="bi bi-info-circle"></i> No tests found.
            </p>
        `;
        return;
    }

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
        html += `
            <tr data-test-id="${test.testId}">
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
    testTableContainer.innerHTML = html;

    // Add notify buttons if needed
    const tpl = document.getElementById('notifyBtnTpl');
    if (tpl) {
        document.querySelectorAll('#testTableContainer tbody tr[data-test-id]')
            .forEach(row => {
                const testId = row.dataset.testId;
                const btn = tpl.content.firstElementChild.cloneNode(true);
                btn.dataset.testId = testId;
                row.querySelector('.action-cell').appendChild(btn);
            });
    }
}

function filterTests() {
    const brand = document.getElementById('bikeBrandFilter').value;
    const type = document.getElementById('bikeTypeFilter').value;
    const workshop = document.getElementById('bikeShopFilter')?.value || '';

    let filteredTests = [...allTests];

    if (brand) {
        filteredTests = filteredTests.filter(test => test.bikeModel.startsWith(brand));
    }
    if (type) {
        filteredTests = filteredTests.filter(test => test.bikeModel.includes(type));
    }
    if (workshop) {
        filteredTests = filteredTests.filter(test => test.workshop === workshop);
    }

    renderTests(filteredTests);
}

async function initializeFilters() {
    try {
        const response = await fetch('/api/bike-model/filters');
        if (!response.ok) throw new Error('Failed to fetch filters');

        const { brands, types } = await response.json();
        const workshopFilterExists = document.getElementById('bikeShopFilter') !== null;
        let workshops = [];

        if (workshopFilterExists) {
            workshops = [...new Set(allTests.map(test => test.workshop))].filter(Boolean);
        }

        populateDropdown('bikeBrandFilter', brands);
        populateDropdown('bikeTypeFilter', types);

        if (workshopFilterExists) {
            populateDropdown('bikeShopFilter', workshops);
        }

        // Set up filter change listeners
        document.getElementById('bikeBrandFilter').addEventListener('change', filterTests);
        document.getElementById('bikeTypeFilter').addEventListener('change', filterTests);
        document.getElementById('resetFilters').addEventListener('click', resetFilters);

        if (workshopFilterExists) {
            document.getElementById('bikeShopFilter').addEventListener('change', filterTests);
        }
    } catch (err) {
        console.error("Failed to load filters", err);
    }
}

function populateDropdown(elementId, options) {
    const dropdown = document.getElementById(elementId);
    if (!dropdown) return;

    dropdown.innerHTML = '<option value="">All</option>';

    options.sort().forEach(option => {
        const opt = document.createElement('option');
        opt.value = option;
        opt.textContent = option;
        dropdown.appendChild(opt);
    });
}

// Reset all filters
function resetFilters() {
    document.getElementById('bikeBrandFilter').value = '';
    document.getElementById('bikeTypeFilter').value = '';
    if (document.getElementById('bikeShopFilter')) {
        document.getElementById('bikeShopFilter').value = '';
    }
    renderTests(allTests);
}

function setupNotifyButtonHandler() {
    testTableContainer.addEventListener('click', async e => {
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
}

async function loadAndDisplayTests() {
    try {
        testTableContainer.innerHTML = `
            <div class="text-center py-5">
                <div class="spinner-border text-primary" style="width: 3rem; height: 3rem;" role="status">
                    <span class="visually-hidden">Loading...</span>
                </div>
                <p class="mt-3 text-muted">Loading test data...</p>
            </div>
        `;

        allTests = await fetchTests();
        renderTests(allTests);
        await initializeFilters();
        setupNotifyButtonHandler();
    } catch (error) {
        console.error("Error:", error);
        testTableContainer.innerHTML = `
            <p class='error-message'>
                <i class="bi bi-exclamation-triangle"></i> 
                Error loading tests. Please try again later.
            </p>
        `;
    }
}

// Initialize
document.addEventListener('DOMContentLoaded', loadAndDisplayTests);