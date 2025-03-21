package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeOwnerDto;

import java.util.List;

public interface BikeOwnerService {
    BikeOwnerDto createBikeOwner(BikeOwnerDto bikeOwnerDto);
    List<BikeOwnerDto> getAllBikeOwners();
}
