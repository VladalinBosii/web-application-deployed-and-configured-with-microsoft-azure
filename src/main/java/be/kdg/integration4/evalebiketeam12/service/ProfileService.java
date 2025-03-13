package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public interface ProfileService {
    public void createProfile(String email, String firstName, String lastName, String password, String role);
}
