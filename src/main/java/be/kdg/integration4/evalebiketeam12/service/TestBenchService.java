package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestBench;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TestBenchService {
    List<TestBench> getTestBenchesByAuthenticationWithBikeShop();
    Optional<TestBench> addTestBench(long bikeShopId, LocalDate productionDate, long version);
    boolean changeTestBench(long id, long bikeShopId);
}
