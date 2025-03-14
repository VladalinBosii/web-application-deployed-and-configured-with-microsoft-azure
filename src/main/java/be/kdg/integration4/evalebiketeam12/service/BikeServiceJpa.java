package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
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
    public Optional<Bike> getBikeWithBikeModelAndOwner(long id) {
        return bikeRepository.findByIdWithBikeModelAndOwner(id);
    }

    @Override
    public boolean isAuthorized(Authentication authentication, long id) {
        String role = authentication.getAuthorities().iterator().next().getAuthority();
        return switch (role) {
            case "ROLE_BIKEOWNER" -> authentication.getName()
                    .equals(String.valueOf(bikeRepository.findByIdWithBikeModelAndOwner(id).orElseThrow(() -> new RuntimeException("Bike with id " + id + " not found"))
                    .getOwner().getEmail()));
            case "ROLE_ADMIN" -> bikeRepository.existsByIdAndAdminEmail(id, authentication.getName());
            case "ROLE_TECHNICIAN" -> bikeRepository.existsByIdAndTechnicianEmail(id, authentication.getName());
            default -> throw new IllegalStateException("Unexpected role: " + role);
        };
    }

    @Override
    public List<Bike> getBikesByAuthenthicationWithModelAndOwner(Authentication authentication) {
        String role = authentication.getAuthorities().iterator().next().getAuthority();
        return switch (role) {
            case "ROLE_SUPERADMIN" -> bikeRepository.findAllWithBikeModelAndOwner();
            case "ROLE_BIKEOWNER" -> bikeRepository.findBikesByOwnerEmailWithBikeModelAndOwner(authentication.getName());
            case "ROLE_ADMIN" -> bikeRepository.findBikesByAdminEmailWithBikeModelAndOwner(authentication.getName());
            case "ROLE_TECHNICIAN" -> bikeRepository.findBikesByTechnicianEmailWithBikeModelAndOwner(authentication.getName());
            default -> throw new IllegalStateException("Unexpected role: " + role);
        };
    }
}
