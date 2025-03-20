package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.*;
import be.kdg.integration4.evalebiketeam12.repository.BikeShopRepository;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import org.apache.poi.sl.draw.geom.GuideIf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class ProfileServiceJpa implements ProfileService {
    private final ProfileRepository profileRepository;
    private final BikeShopRepository bikeShopRepository;
    private final PasswordEncoder passwordEncoder;
    public ProfileServiceJpa(ProfileRepository profileRepository, BikeShopRepository bikeShopRepository, PasswordEncoder passwordEncoder) {
        this.profileRepository = profileRepository;
        this.bikeShopRepository = bikeShopRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public Optional<Profile> addBikeShopEmployee(String email, String firstName, String lastName, String password, String role, long bikeShopId) {
        Profile profile;
        var bikeShop = bikeShopRepository.findById(bikeShopId);
        if (bikeShop.isEmpty()) {
            return Optional.empty();
        }
        System.out.println(bikeShop.get());
        switch (role.toUpperCase()) {
            case "ADMIN":
                profile = new Admin();
                ((Admin) profile).setBikeShop(bikeShop.get());
                break;
            case "TECHNICIAN":
                profile = new Technician();
                ((Technician) profile).setBikeShop(bikeShop.get());
                break;
                default:
                    throw new IllegalArgumentException("Invalid role: " + role);
        }
        profile.setEmail(email);
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profile.setPassword(passwordEncoder.encode(password));
        return Optional.of(profileRepository.save(profile));
    }
}
