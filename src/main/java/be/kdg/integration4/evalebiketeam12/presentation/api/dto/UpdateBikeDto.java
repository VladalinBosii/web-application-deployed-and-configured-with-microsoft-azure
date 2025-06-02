package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import be.kdg.integration4.evalebiketeam12.presentation.customValidations.UniqueChassisNumber;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record UpdateBikeDto(
        @NotBlank(message = "Chassis number must not be blank")
        @UniqueChassisNumber(message = "This chassisNumber already exists")
        String chassisNumber,

        @NotNull(message = "Production date must be provided")
        LocalDate productionDate,

        @Positive(message = "Mileage must be a positive number")
        double mileage,

        @Positive(message = "Accu capacity must be a positive number")
        double accuCapacity,

        @NotNull(message = "Model ID must be provided")
        long modelId,

        @NotNull(message = "Owner ID must be provided")
        long ownerId)
{
}
