package be.kdg.integration4.evalebiketeam12.services;

import be.kdg.integration4.evalebiketeam12.TestHelper;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.*;
import be.kdg.integration4.evalebiketeam12.repository.*;
import be.kdg.integration4.evalebiketeam12.service.TestService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class TestServiceTest {
    @Autowired
    private TestService sut;

    @Autowired
    private TestHelper testHelper;

    @Autowired
    private TestRepository testRepository;

    @Autowired
    private TestResultRepository testResultRepository;

    @Test
    void shouldSaveTestWithValidDataSuccessfully() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("Integration Bikes", "Mechelen", "Belgium");
        var technician = testHelper.createTechnician("integration@test.com", "Integration", "Tester", "password");
        var bikeOwner = testHelper.createBikeOwner("bikeowner@test.com", "Bike", "Owner", "password");
        var bikeModel = testHelper.createBikeModel("Trek", "Powerfly", Size.M, "11-speed",
                "Bosch", Powertrain.MID_DRIVE, 250.0, 625.0, 500.0, 85.0);
        var bike = testHelper.createBike("TREK789", LocalDate.of(2023, 4, 10), 1500.0, 625.0, bikeModel, bikeOwner);
        var testBench = testHelper.createTestBench(bikeShop, LocalDate.of(2024, 2, 1), 3);
        var condition = testHelper.createBikeCondition();
        String testId = "INTEGRATION_TEST_001";
        double horizontalRange = 5.5;
        double verticalRange = 3.2;

        // Act
        sut.saveTest(testId, bike.getId(), testBench.getId(),
                technician.getId(), condition, horizontalRange, verticalRange);

        // Assert
        var savedTestOptional = testRepository.findById(testId);
        assertTrue(savedTestOptional.isPresent());
        var savedTest = savedTestOptional.get();
        assertEquals(testId, savedTest.getTestId());
        assertEquals(bike.getId(), savedTest.getBike().getId());
        assertEquals(testBench.getId(), savedTest.getTestBench().getId());
        assertEquals(technician.getId(), savedTest.getTechnician().getId());
        assertEquals(horizontalRange, savedTest.getHorizontalRange());
        assertEquals(verticalRange, savedTest.getVerticalRange());
        assertNotNull(savedTest.getSavedAt());
        assertEquals(VisualCondition.GOOD, savedTest.getBikeCondition().getTires());
    }

    @Test
    void shouldThrowExceptionWhenBikeNotFound() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("Integration Bikes", "Mechelen", "Belgium");
        var technician = testHelper.createTechnician("integration@test.com", "Integration", "Tester", "password");
        var testBench = testHelper.createTestBench(bikeShop, LocalDate.of(2024, 2, 1), 3);
        var condition = testHelper.createBikeCondition();
        long nonExistentBikeId = 99999L;

        // Act
        Executable action = () -> sut.saveTest("TEST_FAIL_001", nonExistentBikeId, testBench.getId(),
                technician.getId(), condition, 5.0, 3.0);

        // Assert
        var exception = assertThrows(RuntimeException.class, action);
        assertEquals("Bike not found", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTestBenchNotFound() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("Integration Bikes", "Mechelen", "Belgium");
        var technician = testHelper.createTechnician("integration@test.com", "Integration", "Tester", "password");
        var bikeOwner = testHelper.createBikeOwner("bikeowner@test.com", "Bike", "Owner", "password");
        var bikeModel = testHelper.createBikeModel("Trek", "Powerfly", Size.M, "11-speed",
                "Bosch", Powertrain.MID_DRIVE, 250.0, 625.0, 500.0, 85.0);
        var bike = testHelper.createBike("TREK789", LocalDate.of(2023, 4, 10), 1500.0, 625.0, bikeModel, bikeOwner);
        var condition = testHelper.createBikeCondition();
        long nonExistentTestBenchId = 99999L;

        // Act
        Executable action = () -> sut.saveTest("TEST_FAIL_002", bike.getId(), nonExistentTestBenchId,
                technician.getId(), condition, 5.0, 3.0);

        // Assert
        var exception = assertThrows(RuntimeException.class, action);
        assertEquals("Bench not found", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenTechnicianNotFound() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("Integration Bikes", "Mechelen", "Belgium");
        var bikeOwner = testHelper.createBikeOwner("bikeowner@test.com", "Bike", "Owner", "password");
        var bikeModel = testHelper.createBikeModel("Trek", "Powerfly", Size.M, "11-speed",
                "Bosch", Powertrain.MID_DRIVE, 250.0, 625.0, 500.0, 85.0);
        var bike = testHelper.createBike("TREK789", LocalDate.of(2023, 4, 10), 1500.0, 625.0, bikeModel, bikeOwner);
        var testBench = testHelper.createTestBench(bikeShop, LocalDate.of(2024, 2, 1), 3);
        var condition = testHelper.createBikeCondition();
        long nonExistentTechnicianId = 99999L;

        // Act
        Executable action = () -> sut.saveTest("TEST_FAIL_003", bike.getId(), testBench.getId(),
                nonExistentTechnicianId, condition, 5.0, 3.0);

        // Assert
        var exception = assertThrows(RuntimeException.class, action);
        assertEquals("Technician not found", exception.getMessage());
    }

    @Test
    void shouldSaveTestResultsFromCsvSuccessfully() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("Integration Bikes", "Mechelen", "Belgium");
        var technician = testHelper.createTechnician("integration@test.com", "Integration", "Tester", "password");
        var bikeOwner = testHelper.createBikeOwner("bikeowner@test.com", "Bike", "Owner", "password");
        var bikeModel = testHelper.createBikeModel("Trek", "Powerfly", Size.M, "11-speed",
                "Bosch", Powertrain.MID_DRIVE, 250.0, 625.0, 500.0, 85.0);
        var bike = testHelper.createBike("TREK789", LocalDate.of(2023, 4, 10), 1500.0, 625.0, bikeModel, bikeOwner);
        var testBench = testHelper.createTestBench(bikeShop, LocalDate.of(2024, 2, 1), 3);
        var condition = testHelper.createBikeCondition();
        String testId = "CSV_TEST_001";
        sut.saveTest(testId, bike.getId(), testBench.getId(),
                technician.getId(), condition, 5.0, 3.0);

        String csvData = """
            timestamp,batteryVoltage,batteryCurrent,batteryCapacity,batteryTemperatureCelsius,chargeStatus,assistanceLevel,torqueCrankNm,bikeWheelSpeedKmh,cadanceRpm,engineRpm,enginePowerWatt,wheelPowerWatt,rollTorque,loadcellN,rolHz,horizontalInclination,verticalInclination,loadPower,statusPlug
            2024-01-01T10:00:00,48.5,5.2,100.0,25.5,true,3,45.0,25.0,80,1500,300.0,280.0,42.0,200.0,50.0,0.5,1.0,250,true
            2024-01-01T10:00:01,48.3,5.3,99.8,25.6,true,3,46.0,25.2,82,1520,305.0,285.0,43.0,205.0,51.0,0.6,1.1,255,true
            """;

        // Act
        sut.saveTestResultsFromCsv(testId, csvData.getBytes());

        // Assert
        var savedResults = testResultRepository.findByTestId(testId);
        assertEquals(2, savedResults.size());

        var firstResult = savedResults.get(0);
        assertEquals(LocalDateTime.of(2024, 1, 1, 10, 0, 0), firstResult.getTimestamp());
        assertEquals(48.5, firstResult.getBatteryVoltage());
        assertEquals(5.2, firstResult.getBatteryCurrent());
        assertEquals(300.0, firstResult.getEnginePowerWatt());
        assertEquals(280.0, firstResult.getWheelPowerWatt());
        assertTrue(firstResult.isChargeStatus());
        assertEquals(3, firstResult.getAssistanceLevel());

        var secondResult = savedResults.get(1);
        assertEquals(LocalDateTime.of(2024, 1, 1, 10, 0, 1), secondResult.getTimestamp());
        assertEquals(48.3, secondResult.getBatteryVoltage());
        assertEquals(305.0, secondResult.getEnginePowerWatt());
    }

    @Test
    void shouldThrowExceptionWhenCsvTestNotFound() {
        // Arrange
        String nonExistentTestId = "NON_EXISTENT_TEST";
        String csvData = "timestamp,batteryVoltage,batteryCurrent\n2024-01-01T10:00:00,48.5,5.2";

        // Act
        Executable action = () -> sut.saveTestResultsFromCsv(nonExistentTestId, csvData.getBytes());

        // Assert
        var exception = assertThrows(RuntimeException.class, action);
        assertEquals("Test not found", exception.getMessage());
    }

    @Test
    void shouldGetBikeWithModelAndOwnerByTestId() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("Integration Bikes", "Mechelen", "Belgium");
        var technician = testHelper.createTechnician("integration@test.com", "Integration", "Tester", "password");
        var bikeOwner = testHelper.createBikeOwner("bikeowner@test.com", "Bike", "Owner", "password");
        var bikeModel = testHelper.createBikeModel("Trek", "Powerfly", Size.M, "11-speed",
                "Bosch", Powertrain.MID_DRIVE, 250.0, 625.0, 500.0, 85.0);
        var bike = testHelper.createBike("TREK789", LocalDate.of(2023, 4, 10), 1500.0, 625.0, bikeModel, bikeOwner);
        var testBench = testHelper.createTestBench(bikeShop, LocalDate.of(2024, 2, 1), 3);
        var condition = testHelper.createBikeCondition();
        String testId = "BIKE_FETCH_TEST_001";
        sut.saveTest(testId, bike.getId(), testBench.getId(),
                technician.getId(), condition, 5.0, 3.0);

        // Act
        var bikeOptional = sut.getBikeWithModelAndOwnerByTestId(testId);

        // Assert
        assertTrue(bikeOptional.isPresent());
        var retrievedBike = bikeOptional.get();
        assertEquals("TREK789", retrievedBike.getChassisNumber());
        assertEquals("Trek", retrievedBike.getBikeModel().getBrand());
        assertEquals("Powerfly", retrievedBike.getBikeModel().getType());
        assertEquals("bikeowner@test.com", retrievedBike.getOwner().getEmail());
        assertEquals(1500.0, retrievedBike.getMileage());
        assertEquals(625.0, retrievedBike.getAccuCapacity());
    }

    @Test
    void shouldReturnEmptyWhenTestIdNotFoundForBikeFetch() {
        // Arrange
        String nonExistentTestId = "NON_EXISTENT_BIKE_TEST";

        // Act
        var bikeOptional = sut.getBikeWithModelAndOwnerByTestId(nonExistentTestId);

        // Assert
        assertTrue(bikeOptional.isEmpty());
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}