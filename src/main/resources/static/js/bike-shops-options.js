async function fetchBikeShops() {
    const bikeShopSelects = document.getElementsByClassName("bikeShops");

    try {
        const response = await fetch("/api/bike-shops/list", {
            headers: {
                "Accept": "application/json"
            }
        });

        if (response.status === 200) {
            const bikeShops = await response.json();

            // Clear existing options and add new ones to all selects
            Array.from(bikeShopSelects).forEach(select => {
                select.innerHTML = bikeShops.map(bikeShop =>
                    `<option value="${bikeShop.id}">${bikeShop.name}</option>`
                ).join('');
            });
        } else {
            // Set error message for all selects
            Array.from(bikeShopSelects).forEach(select => {
                select.innerHTML = `<option value="">ERROR --- please try again later</option>`;
            });
        }
    } catch (error) {
        console.error("Error fetching bike shops:", error);
        Array.from(bikeShopSelects).forEach(select => {
            select.innerHTML = `<option value="">ERROR --- please try again later</option>`;
        });
    }
}

// Initial fetch
fetchBikeShops();