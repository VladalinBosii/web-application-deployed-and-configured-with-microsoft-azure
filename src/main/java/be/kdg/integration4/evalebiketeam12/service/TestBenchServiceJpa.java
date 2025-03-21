package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestBench;
import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeShopRepository;
import be.kdg.integration4.evalebiketeam12.repository.TestBenchRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TestBenchServiceJpa implements TestBenchService {
    private final TestBenchRepository testBenchRepository;
    private final BikeShopRepository bikeShopRepository;
    public TestBenchServiceJpa(TestBenchRepository testBenchRepository, BikeShopRepository bikeShopRepository) {
        this.testBenchRepository = testBenchRepository;
        this.bikeShopRepository = bikeShopRepository;
    }

    @Override
    public List<TestBench> getTestBenchesWithBikeShop() {
        return testBenchRepository.findAllWithBikeShop();
    }

    @Override
    public Optional<TestBench> addTestBench(long bikeShopId, LocalDate productionDate, long version) {
        var bikeShop = bikeShopRepository.findById(bikeShopId);
        if(bikeShop.isEmpty())
            return Optional.empty();
        var testBench = new TestBench();
        testBench.setBikeShop(bikeShop.get());
        testBench.setProductionDate(productionDate);
        testBench.setVersion(version);
        return Optional.of(testBenchRepository.save(testBench));
    }

    @Override
    public boolean changeTestBench(long id, long bikeShopId) {

    }
}
