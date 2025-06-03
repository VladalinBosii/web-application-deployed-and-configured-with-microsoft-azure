package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ProfileDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateProfileDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.ProfileMapper;
import be.kdg.integration4.evalebiketeam12.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/profiles")
@PreAuthorize("isAuthenticated()")
public class ProfilesController {
    private final ProfileService profileService;
    private final ProfileMapper profileMapper;

    public ProfilesController(ProfileService profileService, ProfileMapper profileMapper) {
        this.profileService = profileService;
        this.profileMapper = profileMapper;
    }

    @GetMapping ("{id}")
    @PreAuthorize("(@profileServiceJpa.isAuthorized(#id))")
    public ResponseEntity<ProfileDto> getProfile(@PathVariable long id) {
        return profileService.getProfile(id)
                .map(profileMapper::toProfileDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}")
    @PreAuthorize("(@profileServiceJpa.isAuthorized(#id)) and !hasAuthority('ROLE_SUPERADMIN')")
    public ResponseEntity<ProfileDto> updateProfile(@PathVariable long id, @RequestBody UpdateProfileDto updateProfile) {
        if(profileService.changeProfile(id, updateProfile.email(), updateProfile.firstName(), updateProfile.lastName())){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
