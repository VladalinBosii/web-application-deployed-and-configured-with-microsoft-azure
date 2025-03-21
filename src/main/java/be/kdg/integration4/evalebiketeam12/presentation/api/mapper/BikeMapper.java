package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BikeMapper {
    @Mapping(source = "bikeModel.brand", target = "brand")
    @Mapping(source = "bikeModel.type", target = "type")
    @Mapping(source = "bikeModel.bikeSize", target = "bikeSize")
    @Mapping(source = "bikeModel.gearType", target = "gearType")
    @Mapping(source = "bikeModel.engineType", target = "engineType")
    @Mapping(source = "bikeModel.powertrain", target = "powertrain")
    @Mapping(source = "bikeModel.maxSupport", target = "maxSupport")
    @Mapping(source = "bikeModel.enginePowerMax", target = "enginePowerMax")
    @Mapping(source = "bikeModel.enginePowerNominal", target = "enginePowerNominal")
    @Mapping(source = "bikeModel.engineTorque", target = "engineTorque")
    @Mapping(source = "owner.firstName", target = "ownerFirstName")
    @Mapping(source = "owner.lastName", target = "ownerLastName")
    @Mapping(source = "owner.email", target = "email")
    BikeDto toBikeDto(Bike bike);
    List<BikeDto> toBikeDtoList(List<Bike> bikes);

    Bike toBike(BikeDto bikeDto);

}
