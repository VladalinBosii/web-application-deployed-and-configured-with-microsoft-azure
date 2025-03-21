package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.TestType;

import java.time.OffsetDateTime;

public record TestResponseDTO(
        String id,
        OffsetDateTime expiryDate,
        String state,
        TestType type,
        int batteryCapacity,
        int maxSupport,
        int enginePowerMax,
        int enginePowerNominal,
        int engineTorque
) {}