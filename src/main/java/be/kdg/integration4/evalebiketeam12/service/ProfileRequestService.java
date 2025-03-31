package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.ProfileRequest;

import java.util.List;

public interface ProfileRequestService {
    List<ProfileRequest> getProfileRequestsWithAdmin();
    List<ProfileRequest> getProfileRequestsWithTechnician();
    void rejectProfileRequest(Long id);
}
