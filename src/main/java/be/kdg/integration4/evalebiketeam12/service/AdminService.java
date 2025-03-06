package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;

import java.util.List;

public interface AdminService {
    List<TechnicianDTO> getAllTechniciansForAdmin(String email);
}
