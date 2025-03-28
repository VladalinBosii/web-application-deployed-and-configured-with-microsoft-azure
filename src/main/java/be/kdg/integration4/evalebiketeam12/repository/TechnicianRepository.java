package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestBench;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TechnicianRepository extends JpaRepository<Technician, Long> {
    List<Technician> findByBikeShopId(Long bikeShopId);
    @Query("select t from Technician t left join fetch t.bikeShop")
    List<Technician> findAllWithBikeShop();
    @Query("select t from Technician t left join fetch t.bikeShop bs join Admin a ON bs.id = a.bikeShop.id WHERE a.email = :email")
    List<Technician> findAllByAdminEmailWithBikeShop(String email);
}
