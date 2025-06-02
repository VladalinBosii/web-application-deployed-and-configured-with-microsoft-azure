package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record NewBikeOwnerDto(
        @NotBlank(message = "First name must not be blank")
        String firstName,
        @NotBlank(message = "Last name must not be blank")
        String lastName,
        @Email(message = "Email must be a valid email address")
        @NotBlank
        String email
) {
}
