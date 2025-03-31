package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ProfileRequestDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.ProfileRequestMapper;
import be.kdg.integration4.evalebiketeam12.service.ProfileRequestService;
import be.kdg.integration4.evalebiketeam12.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profile-requests")
@PreAuthorize("hasRole('ROLE_SUPERADMIN')")
public class RequestsController {
    private final ProfileRequestService profileRequestService;
    private final ProfileRequestMapper profileRequestMapper;
    private final ProfileService profileService;

    public RequestsController(final ProfileRequestService profileRequestService, ProfileRequestMapper profileRequestMapper, ProfileService profileService) {
        this.profileRequestService = profileRequestService;
        this.profileRequestMapper = profileRequestMapper;
        this.profileService = profileService;
    }

    @GetMapping("technician")
    public ResponseEntity<List<ProfileRequestDto>> getTechnicianRequest() {
        var technicianRequests= profileRequestService.getProfileRequestsWithTechnician();
        if (technicianRequests.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(profileRequestMapper.toDto(technicianRequests));
        }
    }


    @GetMapping("/admin")
    public ResponseEntity<List<ProfileRequestDto>> getAdminRequest() {
        var adminRequests= profileRequestService.getProfileRequestsWithAdmin();
        if (adminRequests.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(profileRequestMapper.toDto(adminRequests));
        }
    }

    @DeleteMapping("/{profileId}/reject")
    public ResponseEntity<Void> rejectRequest(@PathVariable Long profileId) {
        try {
            profileService.deleteProfile(profileId);
            return ResponseEntity.ok().build();
        } catch ( Exception e ) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{requestId}/approve")
    public ResponseEntity<Void> acceptRequest(@PathVariable long requestId) {
        try{
            profileRequestService.acceptProfileRequest(requestId);
            return ResponseEntity.ok().build();
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
   }
