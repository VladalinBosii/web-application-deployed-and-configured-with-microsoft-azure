package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BikeOwnerRepository extends JpaRepository<BikeOwner, Long> {
}
