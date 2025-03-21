package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;

public record BikeModelDto(
        long id,
        String brand,
        String type,
        Size bikeSize,
        String gearType,
        String engineType,
        Powertrain powertrain,
        double maxSupport,
        double enginePowerMax,
        double enginePowerNominal,
        double engineTorque
) {
}
