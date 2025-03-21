package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeModel;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeModelDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BikeModelMapper {
    BikeModelDto toBikeModelDto(BikeModel bikeModel);
    List<BikeModelDto> toBikeModelDtoList(List<BikeModel> bikeModelList);
}
