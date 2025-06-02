package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BikeShopRepository extends JpaRepository<BikeShop,Long> {
    @Query("SELECT bs FROM BikeShop bs " +
            "JOIN bs.profiles e ON TYPE(e) = Technician or TYPE(e) = Admin " +
            "WHERE e.email = :email")
    public BikeShop findByEmployeeEmail(String email);

    @Query("SELECT DISTINCT bs.name FROM BikeShop bs WHERE bs.name IS NOT NULL")
    List<String> findBikeShopByName();

    List<BikeShop> findBikesByCountryContainsIgnoreCaseOrCityContainsIgnoreCase(String country,String city);

    @Query("SELECT 0<count(*) FROM BikeShop b JOIN b.profiles p where p.email = :email and b.id = :bikeShopId")
    boolean existsByProfileEmailAndBikeShopId(String email, long bikeShopId);
}
