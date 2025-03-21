package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

public record UpdateAdminDto(
        String email,
        String firstName,
        String lastName,
        long bikeShopId
) {
}
