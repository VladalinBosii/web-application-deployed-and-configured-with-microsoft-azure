package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestBench;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TechnicianRepository extends JpaRepository<Technician, Long> {
    @Query("select t from Technician t right join fetch t.bikeShops")
    List<Technician> findAllWithBikeShop();
    @Query("select t from Technician t right join fetch t.bikeShops bs join bs.profiles a ON TYPE(a) = Admin WHERE a.email = :email")
    List<Technician> findAllByAdminEmailWithBikeShop(String email);
    @Query("SELECT COUNT(t) > 0 FROM Technician t " +
            "JOIN t.bikeShops bs " +
            "JOIN bs.profiles a ON TYPE(a) = Admin " +
            "WHERE t.id = :technicianId AND a.email = :email")
    boolean existsByIdAndEmployeeEmail(long technicianId, String email);

    @Query("SELECT t FROM Technician t JOIN FETCH t.bikeShops bs WHERE bs.name = :name")
    List<Technician> findTechnicianByBikeShops(@Param("name") String name);

}
