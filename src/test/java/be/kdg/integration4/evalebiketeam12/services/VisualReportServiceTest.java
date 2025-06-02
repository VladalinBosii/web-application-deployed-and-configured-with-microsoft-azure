package be.kdg.integration4.evalebiketeam12.services;

import be.kdg.integration4.evalebiketeam12.TestHelper;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.*;
import be.kdg.integration4.evalebiketeam12.service.VisualReportService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import java.time.LocalDate;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class VisualReportServiceTest {
    @Autowired
    private VisualReportService sut;

    @Autowired
    private TestHelper testHelper;

    @Test
    void shouldGetTimeSeriesDataWithValidMetricsInRawMode() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("VisualShop", "Leuven", "Belgium");
        var technician = testHelper.createTechnician("visual@test.com", "Visual", "Tester", "password");
        var bikeOwner = testHelper.createBikeOwner("visualowner@test.com", "Visual", "Owner", "password");
        var bikeModel = testHelper.createBikeModel("Specialized", "Turbo", Size.L, "12-speed",
                "Specialized", Powertrain.MID_DRIVE, 300.0, 700.0, 565.0, 90.0);
        var bike = testHelper.createBike("SPEC123", LocalDate.of(2023, 8, 1), 800.0, 700.0,
                bikeModel, bikeOwner);
        var testBench = testHelper.createTestBench(bikeShop, LocalDate.of(2024, 1, 15), 4);
        var condition = testHelper.createBikeCondition();
        var test = testHelper.createTest("VISUAL_TEST_001", bike, testBench,
                technician, condition, 4.0, 2.5);

        var baseTime = LocalDateTime.of(2024, 1, 1, 10, 0, 0);
        testHelper.createTestResult(test, baseTime, 48.0, 5.0, 300.0, 280.0);
        testHelper.createTestResult(test, baseTime.plusSeconds(30), 47.8, 5.2, 305.0, 285.0);
        testHelper.createTestResult(test, baseTime.plusMinutes(1), 47.5, 5.5, 310.0, 290.0);

        var metrics = java.util.List.of("batteryVoltage", "enginePowerWatt", "wheelPowerWatt");
        String mode = "raw";
        java.time.Duration interval = java.time.Duration.ofMinutes(1);

        // Act
        var timeSeriesData = sut.getTimeSeriesData("VISUAL_TEST_001", metrics, mode, interval);

        // Assert
        assertNotNull(timeSeriesData);
        assertEquals(2, timeSeriesData.size()); // Two time intervals

        var firstInterval = timeSeriesData.get(0);
        assertNotNull(firstInterval.timestamp());
        assertTrue(firstInterval.values().containsKey("batteryVoltage"));
        assertTrue(firstInterval.values().containsKey("enginePowerWatt"));
        assertTrue(firstInterval.values().containsKey("wheelPowerWatt"));
    }

    @Test
    void shouldThrowExceptionWhenNoMetricsProvided() {
        // Arrange
        var emptyMetrics = java.util.List.<String>of();
        String mode = "raw";
        java.time.Duration interval = java.time.Duration.ofMinutes(1);

        // Act & Assert
        var exception = assertThrows(IllegalArgumentException.class,
                () -> sut.getTimeSeriesData("VISUAL_TEST_001", emptyMetrics, mode, interval));
        assertEquals("At least one metric must be specified", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenInvalidModeProvided() {
        // Arrange
        var metrics = java.util.List.of("batteryVoltage");
        String invalidMode = "invalid_mode";
        java.time.Duration interval = java.time.Duration.ofMinutes(1);

        // Act & Assert
        var exception = assertThrows(IllegalArgumentException.class,
                () -> sut.getTimeSeriesData("VISUAL_TEST_001", metrics, invalidMode, interval));
        assertEquals("Mode must be one of 'raw' or 'normalized'", exception.getMessage());
    }

    @Test
    void shouldHandleEmptyTestResultsGracefully() {
        // Arrange - No test results created
        var metrics = java.util.List.of("batteryVoltage", "enginePowerWatt");
        String mode = "raw";
        java.time.Duration interval = java.time.Duration.ofMinutes(1);

        // Act
        var timeSeriesData = sut.getTimeSeriesData("VISUAL_TEST_001", metrics, mode, interval);

        // Assert
        assertNotNull(timeSeriesData);
        assertTrue(timeSeriesData.isEmpty());
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}