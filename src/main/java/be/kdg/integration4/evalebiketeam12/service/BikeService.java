package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeDto;
import org.springframework.security.core.Authentication;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BikeService {
    List<Bike> getAllBikes();
    Optional<Bike> getBike(Long id);
    Optional<Bike> getBikeWithBikeModelAndOwner(long id);
    Optional<Bike> getBikeWithBikeModel(long id);
    boolean isAuthorized(Authentication authentication, long id);
    List<Bike> getBikesByAuthenthicationWithModelAndOwner();
    Optional<Bike> addBike(String chassisNumber, LocalDate productionDate, double mileage, double accuCapacity, long bikeModelId, long ownerId);
}
