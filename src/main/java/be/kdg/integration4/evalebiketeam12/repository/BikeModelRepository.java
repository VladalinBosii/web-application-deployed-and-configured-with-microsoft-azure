package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BikeModelRepository extends JpaRepository<BikeModel, Long> {

    @Query("SELECT DISTINCT b.brand FROM BikeModel b WHERE b.brand IS NOT NULL")
    List<String> findAllBrands();

    @Query("SELECT DISTINCT b.type FROM BikeModel b WHERE b.type IS NOT NULL")
    List<String> findAllTypes();

}
