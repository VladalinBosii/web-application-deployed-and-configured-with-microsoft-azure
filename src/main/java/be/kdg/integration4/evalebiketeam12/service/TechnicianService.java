package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;

import java.util.List;
import java.util.Optional;

public interface TechnicianService {
    Optional<Technician> getTechnicianById(long id);
    List<Technician> getTechniciansbyAuthenticationWithBikeShop();
    void deleteTechnician(long id);
    boolean changeTechnician(long id, String email, String firstName, String lastName, long bikeShopId);
    boolean isAuthorized(long id);
    Long getIdByEmail(String email);
    List<Technician> searchTechniciansByBikeShopName(String bikeShopName);
}
