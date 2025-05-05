package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeCondition;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeConditionDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BikeConditionMapper {
    BikeConditionDto toBikeConditionDto(BikeCondition bikeCondition);
    BikeCondition toBikeCondition(BikeConditionDto bikeConditionDto);
    List<BikeConditionDto> toBikeConditionDtoList(List<BikeCondition> bikeConditions);
}
