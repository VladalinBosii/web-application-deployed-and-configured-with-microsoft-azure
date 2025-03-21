package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestBench;
import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeShopRepository;
import be.kdg.integration4.evalebiketeam12.repository.TestBenchRepository;
import org.springframework.security.core.context.SecurityContextHolder;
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
    public List<TestBench> getTestBenchesByAuthenticationWithBikeShop() {
        return switch (SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()) {
            case "ROLE_SUPERADMIN" -> testBenchRepository.findAllWithBikeShop();
            case "ROLE_ADMIN" -> testBenchRepository.findAllByAdminEmailWithBikeShop(SecurityContextHolder.getContext().getAuthentication().getName());
            case "ROLE_TECHNICIAN" -> testBenchRepository.findAllByTechnicianEmailWithBikeShop(SecurityContextHolder.getContext().getAuthentication().getName());
            default -> throw new IllegalStateException("Unexpected role: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority());
        };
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
        var testBenchOptional = testBenchRepository.findById(id);
        if (testBenchOptional.isEmpty()) {
            return false;
        }
        var testBench = testBenchOptional.get();
        var bikeShopOptional = bikeShopRepository.findById(bikeShopId);
        if(bikeShopOptional.isEmpty()) return false;
        testBench.setBikeShop(bikeShopOptional.get());
        testBenchRepository.save(testBench);
        return true;
    }
}
