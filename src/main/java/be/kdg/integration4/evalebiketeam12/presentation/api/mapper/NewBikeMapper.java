package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeDto;
import org.springframework.stereotype.Component;

@Component
public class NewBikeMapper {

    public NewBikeDto toNewBike(Bike bike) {
        return new NewBikeDto(
                bike.getChassisNumber(),
                bike.getProductionDate(),
                bike.getMileage(),
                bike.getAccuCapacity(),
                bike.getBikeModel().getId(),
                bike.getOwner().getId()
        );
    }
}
