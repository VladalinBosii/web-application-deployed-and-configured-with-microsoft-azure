const bikeShopSelect=document.getElementById("bikeShops")
async function fetchBikeShops() {
    const response = await fetch("/api/bike-shops/list", {
        headers: {
            "Accept": "application/json"
        }
    });
    if (response.status === 200) {
        const bikeShops = await response.json();
        for (const bikeShop of bikeShops) {
            bikeShopSelect.innerHTML += `
                <option value="${bikeShop.id}">${bikeShop.name}</option>
            `
        }
    } else {
        bikeShopSelect.innerHTML = `
                <option value="">ERROR --- please try again later</option>
            `
    }
}

fetchBikeShops();