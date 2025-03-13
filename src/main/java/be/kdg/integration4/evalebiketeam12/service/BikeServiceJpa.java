package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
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
    public List<Bike> getBikesByOwnerEmail(String email) {
        return bikeRepository.findBikesByOwnerEmail(email);
    }

    @Override
    public boolean isOwner(Authentication authentication, long id) {
        return authentication.getName().equals(String.valueOf(bikeRepository.findById(id).orElseThrow().getOwner().getEmail()));
    }

    @Override
    public List<Bike> getBikesByAuthenthicationWithModelAndOwner(Authentication authentication) {
        String role = authentication.getAuthorities().iterator().next().getAuthority();
        return switch (role) {
            case "ROLE_SUPERADMIN" -> bikeRepository.findAll();
            case "ROLE_BIKEOWNER" -> bikeRepository.findBikesByOwnerEmail(authentication.getName());
//            case "ROLE_ADMIN":
//                return
//            case "ROLE_TECHNICIAN":
//                return
            default -> null;
        };
    }
}
