package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import be.kdg.integration4.evalebiketeam12.presentation.customValidations.ValidEmail;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record UpdateBikeOwnerDto(
        @NotBlank(message = "This filed is mandatory")
        String firstName,
        @NotBlank(message = "This field is mandatory")
        String lastName,
        @ValidEmail
        @NotNull(message = "Email is required")
        @NotEmpty(message = "Email cannot be empty")
        String email
) {
}
