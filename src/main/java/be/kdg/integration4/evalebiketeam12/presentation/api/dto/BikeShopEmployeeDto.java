package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

public record BikeShopEmployeeDto(
        String email,
        String firstName,
        String lastName,
        String password,
        String role,
        long bikeShopId
) {
}
