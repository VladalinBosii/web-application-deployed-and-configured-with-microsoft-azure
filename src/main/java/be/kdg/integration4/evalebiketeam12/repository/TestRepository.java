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
        SELECT t
        FROM Test t
        JOIN FETCH t.technician tech
        JOIN FETCH t.bike b
        JOIN FETCH b.owner owner
        JOIN FETCH b.bikeModel model
        JOIN FETCH t.testBench bench
        JOIN FETCH bench.bikeShop shop
        ORDER BY t.savedAt DESC
    """)
    List<Test> findAllTestOverviews();

    @Query("""
       SELECT t
        FROM Test t
        JOIN FETCH t.technician tech
        JOIN FETCH t.bike b
        JOIN FETCH b.owner owner
        JOIN FETCH b.bikeModel model
        JOIN FETCH t.testBench bench
        JOIN FETCH bench.bikeShop shop
           JOIN shop.profiles p ON TYPE(p) = Technician or TYPE(p) = Admin
               WHERE p.email = :email
       ORDER BY t.savedAt DESC
    """)
    List<Test> findAllTestOverviewsByEmployeeEmail(String email);

    @Query("""
       SELECT t
        FROM Test t
        JOIN FETCH t.technician tech
        JOIN FETCH t.bike b
        JOIN FETCH b.owner owner
        JOIN FETCH b.bikeModel model
        JOIN FETCH t.testBench bench
        JOIN FETCH bench.bikeShop shop
       WHERE owner.email = :email
       ORDER BY t.savedAt DESC
    """)
    List<Test> findAllTestOverviewsByOwnerEmail(String email);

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
    SELECT test FROM Test test
        LEFT JOIN FETCH test.bike b
        LEFT JOIN FETCH b.bikeModel m
        LEFT JOIN FETCH b.owner owner
        LEFT JOIN FETCH test.results r
        WHERE test.testId = :testId""")
    Optional<Test> findByIdWithBike(String testId);

    @Query("""
    SELECT test FROM Test test
        LEFT JOIN FETCH test.bike b
        LEFT JOIN FETCH b.bikeModel m
        LEFT JOIN FETCH b.owner owner
        LEFT JOIN FETCH test.results r""")
    List<Test> findAllTestsWithBikes();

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
