package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeModel;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface BikeModelService {
    List<BikeModel> getAllBikeModels();
    Optional<BikeModel> addBikeModel(String brand, String type, Size bikeSize, String gearType, String engineType, Powertrain powertrain, double maxSupport, double enginePowerMax, double enginePowerNominal, double engineTorque);
    Map<String, List<String>> getAvailableBrandsAndTypes();
}