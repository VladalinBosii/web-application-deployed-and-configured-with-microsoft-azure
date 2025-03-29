package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BikeOwnerRepository extends JpaRepository<BikeOwner,Long> {
    @Query("SELECT bo from BikeOwner bo " +
            "JOIN bo.bikeShops bs " +
            "join bs.profiles e ON TYPE(e) = Technician or TYPE(e) = Admin " +
            "where e.email = :email")
    List<BikeOwner> findAllByEmployeeEmail(String email);
}
