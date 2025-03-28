package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestBench;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestBenchRepository extends JpaRepository<TestBench, Long> {
    @Query("select tb from TestBench tb left join fetch tb.bikeShop")
    List<TestBench> findAllWithBikeShop();

    @Query("SELECT tb from TestBench tb "+
            "JOIN fetch tb.bikeShop bs " +
            "JOIN Admin a ON bs.id = a.bikeShop.id " +
            "WHERE a.email = :adminEmail")
    List<TestBench> findAllByAdminEmailWithBikeShop(String adminEmail);

    @Query("SELECT tb from TestBench tb "+
            "JOIN fetch tb.bikeShop bs " +
            "JOIN Technician t ON bs.id = t.bikeShop.id " +
            "WHERE t.email = :technicianEmail")
    List<TestBench> findAllByTechnicianEmailWithBikeShop(String technicianEmail);
}
