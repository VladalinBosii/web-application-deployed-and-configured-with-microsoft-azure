package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Log;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.LogDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LogMapper {

  // @Mapping(source = "id", target = "id")
  // @Mapping(source = "profile_id", target = "email")
  // @Mapping(source = "message", target = "message")
  // @Mapping(source = "timestamp", target = "timestamp")
    LogDto toLogDto(Log log);
    List<LogDto> toLogDtoList(List<Log> logs);
}
