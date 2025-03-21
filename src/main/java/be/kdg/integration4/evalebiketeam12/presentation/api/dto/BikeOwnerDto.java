package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

public record BikeOwnerDto(
        long id,
        String firstName,
        String lastName,
        String email,
        String password
) {
}
