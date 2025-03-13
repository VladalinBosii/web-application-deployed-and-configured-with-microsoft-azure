package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BikeShopRepository extends JpaRepository<BikeShop, long> {

}
