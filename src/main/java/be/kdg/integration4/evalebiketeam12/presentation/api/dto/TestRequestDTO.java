package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.TestType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record TestRequestDTO(
        @NotNull
        String type,

        @Min(1)
        int batteryCapacity,

        @Min(1)
        int maxSupport,

        @Min(1)
        int enginePowerMax,

        @Min(1)
        int enginePowerNominal,

        @Min(1)
        int engineTorque
) {}