package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;

import java.util.Optional;

public interface ProfileService {
    Optional<Profile> getProfile(long id);
    Optional<Profile> getProfileByEmail(String email);
    Optional<Profile> addBikeShopEmployee(String email, String firstName, String lastName, String password, String role);
    void addProfile(String email, String firstName, String lastName, String password, String role);
    void deleteProfile(Long id);
    boolean isAuthorized(long id);
    boolean changeProfile(long id, String email, String firstName, String lastName);
}
