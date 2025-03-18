package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.ProfileRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfileRequestRepository extends JpaRepository<ProfileRequest,Long> {
    Optional<ProfileRequest> findByProfileEmail(String email);
}
