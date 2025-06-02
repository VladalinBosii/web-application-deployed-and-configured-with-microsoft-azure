package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.repository.BikeShopRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    @Override
    public Optional<BikeShop> addBikeShop(String name, String city, String country) {
        var newBikeShop = new BikeShop();
        newBikeShop.setName(name);
        newBikeShop.setCity(city);
        newBikeShop.setCountry(country);
        return Optional.of(bikeShopRepository.save(newBikeShop));
    }

    @Override
    public boolean changeBikeShop(long id, String name, String city, String country) {
        var bikeShopOptional= bikeShopRepository.findById(id);
        if(bikeShopOptional.isEmpty()) {
            return false;
        }
        BikeShop bikeShop = bikeShopOptional.get();
        bikeShop.setName(name);
        bikeShop.setCity(city);
        bikeShop.setCountry(country);
        bikeShopRepository.save(bikeShop);
        return true;
    }

    @Override
    public List<String> getAllBikeShopsByName() {
        return bikeShopRepository.findBikeShopByName();
    }

    @Override
    public List<BikeShop> searchBikeShopsByCountryOrCity(String search) {
        return bikeShopRepository.findBikesByCountryContainsIgnoreCaseOrCityContainsIgnoreCase(search,search);
    }

    @Override
    public boolean isBikeOwnerLinked(String email, long bikeShopId) {
        return bikeShopRepository.existsByProfileEmailAndBikeShopId(email, bikeShopId);
    }
}
