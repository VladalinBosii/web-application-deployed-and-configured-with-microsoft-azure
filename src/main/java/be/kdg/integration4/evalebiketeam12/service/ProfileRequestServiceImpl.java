package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.ProfileRequest;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileRequestServiceImpl implements ProfileRequestService {
    private final ProfileRequestRepository profileRequestRepository;
    private final ProfileRepository profileRepository;

    public ProfileRequestServiceImpl(ProfileRequestRepository profileRequestRepository, ProfileRepository profileRepository) {
        this.profileRequestRepository = profileRequestRepository;
        this.profileRepository = profileRepository;
    }

    @Override
    public List<ProfileRequest> getProfileRequestsWithAdmin() {
        return profileRequestRepository.findAllWithAdmin();
    }

    @Override
    public List<ProfileRequest> getProfileRequestsWithTechnician() {
        return profileRequestRepository.findAllWithTechnician();
    }

    @Override
    public void rejectProfileRequest(Long id) {
        profileRequestRepository.deleteById(id);

    }
}
