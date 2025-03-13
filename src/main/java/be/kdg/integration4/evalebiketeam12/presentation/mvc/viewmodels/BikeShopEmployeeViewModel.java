package be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels;

public record BikeShopEmployeeViewModel(
        long id,
        String firstName,
        String lastName,
        String email,
        String password,
        String role,
        String bikeShopName
) {
}
