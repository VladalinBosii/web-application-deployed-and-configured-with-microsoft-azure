package be.kdg.integration4.evalebiketeam12.security;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRequestRepository;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final ProfileRepository profileRepository;
    private final ProfileRequestRepository profileRequestRepository;

    public CustomUserDetailsService(ProfileRepository profileRepository, ProfileRequestRepository profileRequestRepository) {
        this.profileRepository = profileRepository;
        this.profileRequestRepository = profileRequestRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Profile profile = profileRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));

        if (profile instanceof Technician || profile instanceof Admin) {
            profileRequestRepository.findByProfileEmail(email)
                    .ifPresent(profileRequest -> {
                        throw new UsernameNotFoundException("Login denied: A profile request is pending for " + email);
                    });
        }        return new org.springframework.security.core.userdetails.User(
                profile.getEmail(),
                profile.getPassword(),
                AuthorityUtils.createAuthorityList("ROLE_" + profile.getClass().getSimpleName().toUpperCase())
        );
    }
}