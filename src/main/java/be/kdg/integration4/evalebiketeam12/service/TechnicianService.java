package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;

import java.util.List;

public interface TechnicianService {
    List<TechnicianDTO> getTechniciansForAdminByBikeShop();
    void deleteTechnicians (long technicianId);
}
