package be.kdg.integration4.evalebiketeam12.security;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.*;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRequestRepository;
import org.reflections.Reflections;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final ProfileRepository profileRepository;
    private final ProfileRequestRepository profileRequestRepository;
    private final List<Class<? extends Profile>> requestableRoles;

    public CustomUserDetailsService(ProfileRepository profileRepository, ProfileRequestRepository profileRequestRepository, List<Class<? extends Profile>> requestableRoles) {
        this.profileRepository = profileRepository;
        this.profileRequestRepository = profileRequestRepository;
        this.requestableRoles = requestableRoles;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Profile profile = profileRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
        if(requestableRoles.contains(profile.getClass())) {
            profileRequestRepository.findByProfileEmail(email)
                    .ifPresent(profileRequest -> {
                        throw new UsernameNotFoundException("Login denied: A profile request is pending for " + email);
                    });
        }
        return new org.springframework.security.core.userdetails.User(
                profile.getEmail(),
                profile.getPassword(),
                AuthorityUtils.createAuthorityList("ROLE_" + profile.getClass().getSimpleName().toUpperCase())
        );
    }
}