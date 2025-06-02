package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BikeOwnerRepository extends JpaRepository<BikeOwner,Long> {
    @Query("SELECT bo from BikeOwner bo " +
            "JOIN bo.bikeShops bs " +
            "join bs.profiles e ON TYPE(e) = Technician or TYPE(e) = Admin " +
            "where e.email = :email")
    List<BikeOwner> findAllByEmployeeEmail(String email);

    @Query("SELECT COUNT(bo) > 0 FROM BikeOwner bo " +
            "JOIN bo.bikeShops bs " +
            "JOIN bs.profiles e ON TYPE(e) = Admin or TYPE(e) = Technician " +
            "WHERE bo.id = :bikeOwnerId AND e.email = :email")
    boolean existsByIdAndEmployeeEmail(long bikeOwnerId, String email);

    @Query("""
        SELECT b FROM BikeOwner b WHERE b.email = :email""")
    Optional<BikeOwner> findByEmail(@Param("email") String email);
}
