package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;

import java.util.List;
import java.util.Optional;

public interface AdminService {
    List<Admin> getAllAdminsWithBikeShop();
    Optional<Admin> getAdminById(long id);
    void deleteAdmin(long id);
    boolean changeAdmin(long id, String email, String firstName, String lastName, long bikeShopId);
}
