package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    @Query("select a from Admin a right join fetch a.bikeShops")
    List<Admin> findAllWithBikeShop();
}