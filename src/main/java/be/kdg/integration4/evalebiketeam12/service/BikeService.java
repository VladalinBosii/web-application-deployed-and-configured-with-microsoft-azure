package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import org.springframework.security.core.Authentication;

import java.util.List;
import java.util.Optional;

public interface BikeService {
    List<Bike> getAllBikes();
    Optional<Bike> getBike(Long id);
    List<Bike> getAllBikesWithBikeModelAndOwner();
    Optional<Bike> getBikeWithBikeModelAndOwner(long id);
    Optional<Bike> getBikesByOwnerId(long ownerId);
    List<Bike> getBikesByOwnerEmail(String email);
    boolean isOwner(Authentication authentication, long id);
    List<Bike> getBikesByAuthenthicationWithModelAndOwner(Authentication authentication);
}
