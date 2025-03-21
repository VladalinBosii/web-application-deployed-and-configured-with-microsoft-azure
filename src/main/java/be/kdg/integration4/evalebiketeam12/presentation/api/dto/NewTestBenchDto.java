package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.time.LocalDate;

public record NewTestBenchDto(
        long bikeShopId,
        LocalDate productionDate,
        long version
) {
}
