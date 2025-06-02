package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BikeService {
    List<Bike> getAllBikes();
    Optional<Bike> getBike(Long id);
    Optional<Bike> getBikeWithBikeModelAndOwner(long id);
    Optional<Bike> getBikeWithBikeModel(long id);
    boolean isAuthorized(long id);
    List<Bike> getBikesByAuthenthicationWithModelAndOwner();
    Optional<Bike> addBike(String chassisNumber, LocalDate productionDate, double mileage, double accuCapacity, long bikeModelId, long ownerId);
    List<Bike> getBikesByBrandAndType(String brand, String type);
    boolean updateBike(long id, String chassisNumber, LocalDate productionDate, double mileage, double accuCapacity, long bikeModelId, long ownerId);
}
