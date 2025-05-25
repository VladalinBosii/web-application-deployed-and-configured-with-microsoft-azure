package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record NewBikeModelDto(
        @NotBlank(message = "Brand must not be blank")
        String brand,

        @NotBlank(message = "Type must not be blank")
        String type,

        @NotNull(message = "Bike size must be provided")
        Size bikeSize,

        @NotBlank(message = "Gear type must not be blank")
        String gearType,

        @NotBlank(message = "Engine type must not be blank")
        String engineType,

        @NotNull(message = "Powertrain must be provided")
        Powertrain powertrain,

        @Positive(message = "Max support must be a positive number")
        double maxSupport,

        @Positive(message = "Engine max power must be a positive number")
        double enginePowerMax,

        @Positive(message = "Engine nominal power must be a positive number")
        double enginePowerNominal,

        @Positive(message = "Engine torque must be a positive number")
        double engineTorque
) {
}
