package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import java.util.List;
import java.util.Optional;

public interface BikeService {
    List<Bike> getAllBikes();
    Optional<Bike> getBike(Long id);
    List<Bike> getAllBikesWithBikeModelAndOwner();
    Optional<Bike> getBikeWithBikeModelAndOwner(long id);
    Optional<Bike> getBikesByOwnerId(long ownerId);
    Optional<Bike> getBikesByOwnerEmail(String email);
}
