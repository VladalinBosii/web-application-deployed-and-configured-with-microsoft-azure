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
    }
}

document.addEventListener('DOMContentLoaded', loadShops);