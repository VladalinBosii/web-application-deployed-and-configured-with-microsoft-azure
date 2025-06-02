package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import be.kdg.integration4.evalebiketeam12.presentation.customValidations.ValidEmail;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateTechnicianDto(
        @ValidEmail
        @NotNull(message = "Email is required")
        @NotEmpty(message = "Email cannot be empty")
        String email,
        @Size(min=3, max=100, message = "Name should have length between 3 and 100")
        String firstName,
        @Size(min=3, max=100, message = "Name should have length between 3 and 100")
        String lastName,
        long bikeShopId
) {
}
