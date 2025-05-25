package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateBikeShopDto(
        @NotBlank
        String name,
        @NotBlank
        String city,
        @NotBlank
        String country
) {
}
