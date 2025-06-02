package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

public record BikeShopDto(
        long id,
        String name,
        String city,
        String country,
        boolean modifiable,
        boolean linked
) {
}
