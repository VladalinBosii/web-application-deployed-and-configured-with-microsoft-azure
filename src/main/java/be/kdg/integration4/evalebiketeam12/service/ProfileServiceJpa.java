package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.*;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProfileServiceJpa implements ProfileService {
    @Autowired
    private ProfileRepository profileRepository;
    @Override
    public void createBikeShopEmployee(String email, String firstName, String lastName, String password, String role, BikeShop bikeShop) {
        Profile profile;
        switch (role) {
            case "ADMIN":
                profile = new Admin();
                ((Admin) profile).setBikeShop(bikeShop);
                break;
            case "TECHNICIAN":
                profile = new Technician();
                ((Technician) profile).setBikeShop(bikeShop);
                break;
                default:
                    throw new IllegalArgumentException("Invalid role: " + role);
        }
        profile.setEmail(email);
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profile.setPassword(password);
    }
}
