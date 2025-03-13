package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateTechnicianDto;
import org.springframework.stereotype.Component;

@Component
public class TechnicianMapper {

    public TechnicianDTO toDto(Technician technician) {
        return new TechnicianDTO(
                technician.getId(),
                technician.getFirstName(),
                technician.getLastName(),
                technician.getEmail()
        );
    }

    public Technician toEntity(TechnicianDTO technicianDTO) {
        Technician technician = new Technician();
        technician.setId(technicianDTO.id());
        technician.setFirstName(technicianDTO.firstName());
        technician.setLastName(technicianDTO.lastName());
        technician.setEmail(technicianDTO.email());
        return technician;
    }

    public UpdateTechnicianDto toUpdateDto(Technician technician) {
        return new UpdateTechnicianDto(
                technician.getFirstName(),
                technician.getLastName()
        );
    }
}
