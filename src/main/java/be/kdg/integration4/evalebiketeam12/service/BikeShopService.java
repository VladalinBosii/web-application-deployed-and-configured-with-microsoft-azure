package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface BikeShopService {
    List<BikeShop> getAllBikeShops();
    Optional<BikeShop> addBikeShop(String name, String city, String country);
    boolean changeBikeShop(long id, String name, String city, String country);
    List<String> getAllBikeShopsByName();
    List<BikeShop> searchBikeShopsByCountryOrCity(String search);
    boolean isBikeOwnerLinked(String email, long bikeShopId);
}
