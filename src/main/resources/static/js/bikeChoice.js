const bikesDiv = document.getElementById('bikes');

async function fetchBikes() {
    const response = await fetch("/api/bikes", {
        headers: {
            "Accept": "application/json"
        }
    });

    if (response.status === 200) {
        const bikes = await response.json();
        for (const bike of bikes) {
            bikesDiv.innerHTML += `
            <div class="col-md-4 mb-4">
                <div class="card feature-card">
                    <div class="card-body">
                        <h5 class="card-title">${bike.brand} ${bike.type}</h5>
                        <p class="card-text">Owner: ${bike.ownerFirstName} ${bike.ownerLastName}</p>
                        <a href="/safety-check?bikeId=${bike.id}" class="btn btn-primary-custom">Test Bike</a>
                    </div>
                </div>
            </div>
            `;
        }
    } else {
        console.error("Failed to fetch bikes:", response.statusText);
    }
}

fetchBikes();