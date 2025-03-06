package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TechnicianMapper {
    TechnicianDTO toDto(Technician technician);
    Technician toEntity(TechnicianDTO technicianDTO);
}
