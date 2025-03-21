package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.time.LocalDate;

public record TestBenchDto(
        long id,
        long version,
        LocalDate productionDate,
        String bikeShopName
) {
}
