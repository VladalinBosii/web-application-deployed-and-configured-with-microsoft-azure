package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.time.LocalDate;

public record NewBikeDto(
        String chassisNumber,
        LocalDate productionDate,
        double mileage,
        double accuCapacity,
        long modelId,
        long ownerId) {
}

