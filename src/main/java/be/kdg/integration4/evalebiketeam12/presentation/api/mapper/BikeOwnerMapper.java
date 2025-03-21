package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeOwnerDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BikeOwnerMapper {
    BikeOwnerDto toBikeOwnerDto(BikeOwner bikeOwner);
    BikeOwner toBikeOwner(BikeOwnerDto bikeOwnerDto);
    List<BikeOwnerDto> toBikeOwnerDtos(List<BikeOwner> bikeOwners);
}
