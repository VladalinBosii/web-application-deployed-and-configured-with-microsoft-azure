package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ProfileRequestDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.ProfileRequestMapper;
import be.kdg.integration4.evalebiketeam12.service.ProfileRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/profile-requests")
public class RequestsController {
    private final ProfileRequestService profileRequestService;
    private final ProfileRequestMapper profileRequestMapper;

    public RequestsController(final ProfileRequestService profileRequestService, ProfileRequestMapper profileRequestMapper) {
        this.profileRequestService = profileRequestService;
        this.profileRequestMapper = profileRequestMapper;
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
}
