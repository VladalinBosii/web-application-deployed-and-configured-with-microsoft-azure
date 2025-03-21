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

fetchBikeShops();