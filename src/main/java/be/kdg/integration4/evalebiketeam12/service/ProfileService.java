package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;

public interface ProfileService {
    public void createBikeShopEmployee(String email, String firstName, String lastName, String password, String role, BikeShop bikeShop);
}
