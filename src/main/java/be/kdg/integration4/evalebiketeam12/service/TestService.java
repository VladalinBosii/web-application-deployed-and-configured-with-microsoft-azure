package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;

import java.util.List;
import java.util.Optional;

public interface TestService {
    void saveTestResultsFromCsv(String testId, byte[] csvData);
    void saveTest(String  testId, Long bikeId, Long technicianId, Long testbenchId, BikeCondition condition);
    List<Test> getAllTests();
    boolean isAuthorized(String testId);
    Optional<Test> getTest(String testId);
}
// Methods on tests