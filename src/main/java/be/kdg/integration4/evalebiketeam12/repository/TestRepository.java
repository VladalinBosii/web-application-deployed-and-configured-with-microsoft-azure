package be.kdg.integration4.evalebiketeam12.repository;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;


public interface TestRepository extends JpaRepository<Test, String> {
    @Query("""
            SELECT new be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto(
           t.testId,
           CONCAT(tech.firstName, ' ', tech.lastName),
           CONCAT(owner.firstName, ' ', owner.lastName),
           CONCAT(model.brand, ' ', model.type),
           shop.name,
           t.savedAt
       )
       FROM Test t
       JOIN t.technician tech
       JOIN t.bike b
       JOIN b.owner owner
       JOIN b.bikeModel model
       JOIN t.testBench bench
       JOIN bench.bikeShop shop
       ORDER BY t.savedAt DESC
    """)
    List<TestOverviewDto> findAllTestOverviews();

    @Query("""
            SELECT new be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto(
           t.testId,
           CONCAT(tech.firstName, ' ', tech.lastName),
           CONCAT(owner.firstName, ' ', owner.lastName),
           CONCAT(model.brand, ' ', model.type),
           shop.name,
           t.savedAt
       )
       FROM Test t
       JOIN t.technician tech
       JOIN t.bike b
       JOIN b.owner owner
       JOIN b.bikeModel model
       JOIN t.testBench bench
       JOIN bench.bikeShop shop
           JOIN shop.profiles p ON TYPE(p) = Technician or TYPE(p) = Admin
               WHERE p.email = :email
       ORDER BY t.savedAt DESC
    """)
    List<TestOverviewDto> findAllTestOverviewsByEmployeeEmail(String email);

    @Query("""
            SELECT new be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto(
           t.testId,
           CONCAT(tech.firstName, ' ', tech.lastName),
           CONCAT(owner.firstName, ' ', owner.lastName),
           CONCAT(model.brand, ' ', model.type),
           shop.name,
           t.savedAt
       )
       FROM Test t
       JOIN t.technician tech
       JOIN t.bike b
       JOIN b.owner owner
       JOIN b.bikeModel model
       JOIN t.testBench bench
       JOIN bench.bikeShop shop
       WHERE owner.email = :email
       ORDER BY t.savedAt DESC
    """)
    List<TestOverviewDto> findAllTestOverviewsByOwnerEmail(String email);

    @Query("""
    SELECT count(t)>0 FROM Test t
        JOIN t.testBench bench
            JOIN bench.bikeShop shop\s
                JOIN shop.profiles p ON TYPE(p) = Admin or TYPE(p) = Technician\s
                    WHERE p.email = :email AND t.testId = :testId""")
    boolean existsByIdAndEmployeeEmail(String testId, String email);

    @Query("""
    SELECT count(t)>0 FROM Test t 
        JOIN t.bike b
            JOIN b.owner owner
                where owner.email = :email AND t.testId = :testId""")
    boolean existsByIdAndBikeOwnerEmail(String testId, String email);

    @Query("""
        select b
          from Test t
          join t.bike b
          left join fetch b.bikeModel
          left join fetch b.owner
         where t.testId = :testId
        """)
    Optional<Bike> findByTestIdWithBikeModelAndOwner(String testId);
}
