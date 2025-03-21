package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import be.kdg.integration4.evalebiketeam12.repository.AdminRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeShopRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceJpa implements AdminService {
    private final AdminRepository adminRepository;
    private final BikeShopRepository bikeShopRepository;
    public AdminServiceJpa(AdminRepository adminRepository, BikeShopRepository bikeShopRepository) {
        this.adminRepository = adminRepository;
        this.bikeShopRepository = bikeShopRepository;
    }

    @Override
    public List<Admin> getAllAdminsWithBikeShop() {
        return adminRepository.findAllWithBikeShop();
    }

    @Override
    public Optional<Admin> getAdminById(long id) {
        return adminRepository.findById(id);
    }

    @Override
    public void deleteAdmin(long id) {
        adminRepository.deleteById(id);
    }

    @Override
    @Transactional
    public boolean changeAdmin(long id, String email, String firstName, String lastName, long bikeShopId) {
        var adminOptional = adminRepository.findById(id);
        if (adminOptional.isEmpty()) {
            return false;
        }
        var admin = adminOptional.get();
        admin.setEmail(email);
        admin.setFirstName(firstName);
        admin.setLastName(lastName);
        admin.setBikeShop(bikeShopRepository.findById(bikeShopId).isEmpty() ? null : bikeShopRepository.findById(bikeShopId).get());
        adminRepository.save(admin);
        return true;
    }
}
