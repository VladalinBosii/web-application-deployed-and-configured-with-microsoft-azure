package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TechnicianRepository extends JpaRepository<Technician, Long> {
    @Query("select t from Technician t left join fetch t.bikeShops")
    List<Technician> findAllWithBikeShop();
    @Query("select t from Technician t left join fetch t.bikeShops bs join bs.profiles a ON TYPE(a) = Admin WHERE a.email = :email")
    List<Technician> findAllByAdminEmailWithBikeShop(String email);
}
