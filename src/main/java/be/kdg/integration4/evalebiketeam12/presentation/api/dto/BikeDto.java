package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;

import java.time.LocalDate;

public record BikeDto(
        long id,
        String chassisNumber,
        LocalDate productionDate,
        double mileage,
        double accuCapacity,
        String brand,
        String type,
        Size bikeSize,
        String gearType,
        String engineType,
        Powertrain powertrain,
        double maxSupport,
        double enginePowerMax,
        double enginePowerNominal,
        double engineTorque,
        String ownerFirstName,
        String ownerLastName,
        String email
) {
}
