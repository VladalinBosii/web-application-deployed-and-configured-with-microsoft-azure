package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Errors.TestBenchError;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestBenchErrorRepository extends JpaRepository<TestBenchError, Long> {

    // Find only errors belonging to the admin’s workshop
    @Query("""
        SELECT tbe
        FROM TestBenchError tbe
        JOIN tbe.test test
        JOIN test.testBench tb
        JOIN tb.bikeShop bs
        JOIN bs.profiles a ON TYPE(a) = Admin
        WHERE a.email = :adminEmail
    """)
    List<TestBenchError> findByAdminEmail(String adminEmail);
}

