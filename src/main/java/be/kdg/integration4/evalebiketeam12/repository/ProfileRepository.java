package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile,Long> {
    Optional<Profile> findByEmail(String email);
    @Query("SELECT t.id FROM Profile t WHERE t.email = :email")
    Long findIdByEmail (String email);

}
