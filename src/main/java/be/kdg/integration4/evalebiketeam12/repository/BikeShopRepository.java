package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BikeShopRepository extends JpaRepository<BikeShop,Long> {
    @Query("SELECT bs FROM BikeShop bs " +
            "JOIN bs.profiles t ON TYPE(t) = Technician " +
            "WHERE t.email = :email")
    public BikeShop findByTechnicianEmail(String email);
}
