package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;

import java.util.List;

public interface TechnicianService {
    List<TechnicianDTO> getAllTechniciansForAdmin(String email);
    void deleteTechnicians (long technicianId);
}
