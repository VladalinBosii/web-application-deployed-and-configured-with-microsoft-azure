package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.*;
import be.kdg.integration4.evalebiketeam12.repository.BikeShopRepository;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRequestRepository;
import org.apache.poi.sl.draw.geom.GuideIf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
public class ProfileServiceJpa implements ProfileService {
    private final ProfileRepository profileRepository;
    private final BikeShopRepository bikeShopRepository;
    private final ProfileRequestRepository profileRequestRepository;
    private final PasswordEncoder passwordEncoder;
    public ProfileServiceJpa(ProfileRepository profileRepository, BikeShopRepository bikeShopRepository, ProfileRequestRepository profileRequestRepository, PasswordEncoder passwordEncoder) {
        this.profileRepository = profileRepository;
        this.bikeShopRepository = bikeShopRepository;
        this.profileRequestRepository = profileRequestRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Optional<Profile> getProfile(long id) {
        return profileRepository.findById(id);
    }

    @Override
    public Optional<Profile> getProfileByEmail(String email) {
        return profileRepository.findByEmail(email);
    }

    @Override
    public void addProfile(String email, String firstName, String lastName, String password, String role) {
        if (!password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) {
            throw new IllegalArgumentException("\"Password must be at least 8 characters long, and include at least one uppercase letter, one digit, and one special character (@$!%*?&)");
        }
        if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        Profile profile = switch (role.toUpperCase()) {
            case "ADMIN" -> new Admin();
            case "TECHNICIAN" -> new Technician();
            case "BIKEOWNER" -> new BikeOwner();
            default -> throw new IllegalArgumentException("Invalid role: " + role);
        };

        profile.setEmail(email);
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profile.setPassword(passwordEncoder.encode(password));

        profileRepository.save(profile);

        if (role.equalsIgnoreCase("ADMIN") || role.equalsIgnoreCase("TECHNICIAN")) {
            ProfileRequest profileRequest = new ProfileRequest();
            profileRequest.setProfile(profile);
            profileRequest.setRequestDate(LocalDateTime.now());
            profileRequestRepository.save(profileRequest);
        }
    }

    @Override
    public void deleteProfile(Long id){
        profileRepository.deleteById(id);
    }

    @Override
    public boolean isAuthorized(long id) {
        return profileRepository.existsByEmailAndId(SecurityContextHolder.getContext().getAuthentication().getName(),id);
    }

    @Override
    public boolean changeProfile(long id, String email, String firstName, String lastName) {
        var profileOptional = profileRepository.findById(id);
        if (profileOptional.isEmpty()) {
            return false;
        }

        var profile = profileOptional.get();
        profile.setEmail(email);
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profileRepository.save(profile);

        return true;
    }


}
