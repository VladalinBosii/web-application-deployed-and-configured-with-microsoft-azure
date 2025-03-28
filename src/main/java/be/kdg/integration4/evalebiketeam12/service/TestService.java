package be.kdg.integration4.evalebiketeam12.service;;

public interface TestService {
    void saveTestResultsFromCsv(String testId, byte[] csvData);
    void saveTest(String  testId, Long bikeId, Long technicianId, Long testbenchId );
}
