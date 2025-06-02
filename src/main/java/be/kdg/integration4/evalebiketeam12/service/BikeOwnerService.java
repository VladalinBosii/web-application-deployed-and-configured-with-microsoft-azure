package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;

import java.util.List;
import java.util.Optional;

public interface BikeOwnerService {
    Optional<BikeOwner> createBikeOwner(String firstName, String lastName, String email);
    List<BikeOwner> getAllBikeOwnersByAuthenthication();
    boolean changeBikeOwner(long profileId, long bikeShopId, boolean addBikeShopToBikeOwner);
    boolean isAuthorized(long id);
}
