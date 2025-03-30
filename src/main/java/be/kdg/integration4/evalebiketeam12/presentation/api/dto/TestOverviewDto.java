package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.time.LocalDateTime;

public record TestOverviewDto(
        String testId,
        String technicianName,
        String customerName,
        String bikeModel,
        String workshop,
        LocalDateTime savedAt
) {}
