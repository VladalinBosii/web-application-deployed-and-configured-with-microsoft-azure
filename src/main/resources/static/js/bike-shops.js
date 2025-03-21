// shops.js
async function loadShops() {
    try {
        const response = await fetch('/api/bike-shops');
        if (!response.ok) throw new Error('Failed to load shops');
        const shops = await response.json();

        const container = document.getElementById('shopsContainer');
        container.innerHTML = '';

        shops.forEach(shop => {
            const card = document.createElement('div');
            card.className = 'col-md-4 mb-4';
            card.innerHTML = `
        <div class="card shop-card h-100">
          <div class="card-body">
            <h5 class="card-title">${shop.name}</h5>
            <p class="card-text">
              <i class="bi bi-geo-alt"></i> ${shop.city}, ${shop.country}
            </p>
            <a href="/shop-details.html?id=${shop.id}" class="btn btn-primary">View Details</a>
          </div>
        </div>
      `;
            container.appendChild(card);
        });

    } catch (error) {
        console.error('Error loading shops:', error);
const bikeShopSelects = document.querySelectorAll('.bikeShops');
async function fetchBikeShops() {
    const response = await fetch("/api/bike-shops", {
        headers: {
            "Accept": "application/json"
        }
    });

    if (response.status === 200) {
        const bikeShops = await response.json();

        // Loop through all elements with the class .bikeShops
        bikeShopSelects.forEach(bikeShopSelect => {
            bikeShopSelect.innerHTML = ''; // Clear existing options
            for (const bikeShop of bikeShops) {
                bikeShopSelect.innerHTML += `
                    <option value="${bikeShop.id}">${bikeShop.name}</option>
                `;
            }
        });
    } else {
        // Handle error for all dropdowns
        bikeShopSelects.forEach(bikeShopSelect => {
            bikeShopSelect.innerHTML = `
                <option value="">ERROR --- please try again later</option>
            `;
        });
    }
}

fetchBikeShops();