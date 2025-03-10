package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BikeServiceJpa implements BikeService {
    private static final Logger logger =
            LoggerFactory.getLogger(BikeServiceJpa.class);
    BikeRepository bikeRepository;
    public BikeServiceJpa(BikeRepository bikeRepository) {
        this.bikeRepository = bikeRepository;
    }

    @Override
    public List<Bike> getAllBikes() {
        return bikeRepository.findAll();
    }

    @Override
    public Optional<Bike> getBike(Long id) {
        return bikeRepository.findById(id);
    }

    @Override
    public List<Bike> getAllBikesWithBikeModelAndOwner() {
        return bikeRepository.findAll();
    }

    @Override
    public Optional<Bike> getBikeWithBikeModelAndOwner(long id) {
        return bikeRepository.findById(id);
    }

    @Override
    public Optional<Bike> getBikesByOwnerId(long ownerId) {
        return bikeRepository.findBikesByOwnerId(ownerId);
    }

    @Override
    public Optional<Bike> getBikesByOwnerEmail(String email) {
        return bikeRepository.findBikesByOwnerEmail(email);
    }
}
