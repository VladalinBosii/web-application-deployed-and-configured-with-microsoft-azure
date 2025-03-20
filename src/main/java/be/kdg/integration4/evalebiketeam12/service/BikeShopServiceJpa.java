package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.repository.BikeShopRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BikeShopServiceJpa implements BikeShopService {
    BikeShopRepository bikeShopRepository;
    public BikeShopServiceJpa(BikeShopRepository bikeShopRepository) {
        this.bikeShopRepository = bikeShopRepository;
    }
    @Override
    public List<BikeShop> getAllBikeShops() {
        return bikeShopRepository.findAll();
    }
}
