package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.ProfileRequest;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileRequestServiceImpl implements ProfileRequestService {
    private final ProfileRequestRepository profileRequestRepository;

    public ProfileRequestServiceImpl(ProfileRequestRepository profileRequestRepository) {
        this.profileRequestRepository = profileRequestRepository;
    }

    @Override
    public List<ProfileRequest> getProfileRequestsWithAdmin() {
        return profileRequestRepository.findAllWithAdmin();
    }

    @Override
    public List<ProfileRequest> getProfileRequestsWithTechnician() {
        return profileRequestRepository.findAllWithTechnician();
    }
}
