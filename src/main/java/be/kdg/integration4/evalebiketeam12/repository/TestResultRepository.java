package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TestResultRepository extends JpaRepository<TestResult, Long> {

    @Query("SELECT r FROM TestResult r WHERE r.test.testId = :testId ORDER BY r.timestamp ASC")
    List<TestResult> findByTest_TestId(@Param("testId") String testId);

}

