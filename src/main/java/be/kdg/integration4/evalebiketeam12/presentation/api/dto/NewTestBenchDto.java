package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record NewTestBenchDto(
        @NotNull(message = "This field is mandatory")
        long bikeShopId,
        @NotBlank(message = "This field is mandatory")
        LocalDate productionDate,
        @Positive(message = "The value should be positive")
        long version
) {
}
