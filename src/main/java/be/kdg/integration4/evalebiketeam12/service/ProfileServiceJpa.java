package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileServiceJpa implements ProfileService {
    @Autowired
    private ProfileRepository profileRepository;
    @Override
    public void createProfile(String email, String firstName, String lastName, String password, String role) {
        BikeOwner bikeOwner = new BikeOwner();
        profileRepository.save(bikeOwner);
    }
}
