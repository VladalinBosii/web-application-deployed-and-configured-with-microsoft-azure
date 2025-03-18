package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeShopEmployeeDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BikeShopEmployeeMapper {
    BikeShopEmployeeDto toBikeShopEmployeeDto(Profile profile);
}
