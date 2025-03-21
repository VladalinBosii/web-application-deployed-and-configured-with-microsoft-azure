package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ErrorDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface Errormapper {
    ErrorDto toErrorDto(Error error);
    List<ErrorDto> toErrorDtoList(List<Error> errors);
}
