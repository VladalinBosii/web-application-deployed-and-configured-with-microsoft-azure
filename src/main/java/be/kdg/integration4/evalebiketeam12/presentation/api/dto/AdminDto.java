package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

public record AdminDto(
        long id,
        String email,
        String firstName,
        String lastName,
        String bikeShopName
) {
}
