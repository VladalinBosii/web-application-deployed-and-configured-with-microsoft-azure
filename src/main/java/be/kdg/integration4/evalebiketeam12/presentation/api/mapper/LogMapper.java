package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Log;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.LogDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LogMapper {
    LogDto toLogDto(Log log);
    List<LogDto> toLogDtoList(List<Log> logs);
}
