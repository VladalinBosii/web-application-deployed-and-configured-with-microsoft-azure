package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;

import java.util.Optional;

public interface ProfileService {
    Optional<Profile> addBikeShopEmployee(String email, String firstName, String lastName, String password, String role);
    void deleteProfile(Long id);
}
