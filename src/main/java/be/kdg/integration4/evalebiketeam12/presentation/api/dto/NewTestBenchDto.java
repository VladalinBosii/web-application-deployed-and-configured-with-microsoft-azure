package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record NewTestBenchDto(
        @NotNull
        long bikeShopId,
        @NotBlank
        LocalDate productionDate,
        @Positive
        long version
) {
}
