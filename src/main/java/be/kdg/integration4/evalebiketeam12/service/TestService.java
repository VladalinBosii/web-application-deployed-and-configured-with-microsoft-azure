package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto;

import java.util.List;
import java.util.Optional;

public interface TestService {
    void saveTestResultsFromCsv(String testId, byte[] csvData);
    void saveTest(String  testId, Long bikeId, Long technicianId, Long testbenchId );
    List<TestOverviewDto> getAllTests();
    Optional<Bike> getBikeWithModelAndOwnerByTestId(String testId);
}
