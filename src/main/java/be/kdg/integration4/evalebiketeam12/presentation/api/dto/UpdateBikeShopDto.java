package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateBikeShopDto(
        @NotBlank(message = "This field is mandatory")
        String name,
        @NotBlank(message = "This field is mandatory")
        String city,
        @NotBlank(message = "This field is mandatory")
        String country
) {
}
