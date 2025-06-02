package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;

import java.util.List;
import java.util.Optional;

public interface TestService {
    void saveTestResultsFromCsv(String testId, byte[] csvData);
    Optional<Bike> getBikeWithModelAndOwnerByTestId(String testId);
    void saveTest(String  testId, Long bikeId, Long technicianId, Long testbenchId, BikeCondition condition,double horizontalRange,double verticalRange);
    List<Test> getAllTests();
    boolean isAuthorized(String testId);
    Optional<Test> getTest(String testId);
}
