package be.kdg.integration4.evalebiketeam12.repositories;

import be.kdg.integration4.evalebiketeam12.TestHelper;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.*;

import be.kdg.integration4.evalebiketeam12.repository.TestRepository;
import be.kdg.integration4.evalebiketeam12.repository.TestResultRepository;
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
class TestRepositoryTest {
    @Autowired
    private TestRepository sut;

    @Autowired
    private TestResultRepository testResultRepository;

    @Autowired
    private TestHelper testHelper;

    @Test
    void shouldDeleteTestResultsWhenTestIsDeleted() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("TestShop", "TestCity", "TestCountry");
        var admin = testHelper.createAdmin("admin@test.com", "Admin", "User", "password");
        var technician = testHelper.createTechnician("tech@test.com", "Tech", "User", "password");
        var bikeOwner = testHelper.createBikeOwner("owner@test.com", "Owner", "User", "password");
        var bikeModel = testHelper.createBikeModel("TestBrand", "TestType", Size.M, "7-speed",
                "Electric", Powertrain.MID_DRIVE, 250.0, 500.0, 350.0, 75.0);
        var bike = testHelper.createBike("TEST123", LocalDate.of(2023, 1, 1), 1000.0, 500.0, bikeModel, bikeOwner);
        var testBench = testHelper.createTestBench(bikeShop, LocalDate.of(2024, 1, 1), 1);
        var condition = testHelper.createBikeCondition();
        var test = testHelper.createTest("TEST_CASCADE_001", bike, testBench, technician, condition, 5.0, 3.0);

        // Create multiple test results
        var testResult1 = testHelper.createTestResult(test, LocalDateTime.now().minusMinutes(10), 48.0, 5.0, 300.0, 280.0);
        var testResult2 = testHelper.createTestResult(test, LocalDateTime.now().minusMinutes(5), 47.5, 5.2, 305.0, 285.0);
        var testResult3 = testHelper.createTestResult(test, LocalDateTime.now(), 47.0, 5.5, 310.0, 290.0);

        // Verify test results exist
        assertEquals(3, testResultRepository.findByTestId("TEST_CASCADE_001").size());

        // Act - Delete the test
        sut.deleteById("TEST_CASCADE_001");

        // Assert - All associated test results should be deleted due to cascade
        assertTrue(testResultRepository.findByTestId("TEST_CASCADE_001").isEmpty());
        assertFalse(sut.existsById("TEST_CASCADE_001"));
    }

    @Test
    void shouldFindTestWithAllAssociatedEntities() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("KDG Bikes", "Antwerp", "Belgium");
        var technician = testHelper.createTechnician("technician@kdg.be", "John", "Doe", "tech123");
        var bikeOwner = testHelper.createBikeOwner("owner@test.com", "Jane", "Smith", "owner123");
        var bikeModel = testHelper.createBikeModel("Giant", "Explore E+", Size.L, "8-speed",
                "Yamaha", Powertrain.MID_DRIVE, 320.0, 500.0, 400.0, 80.0);
        var bike = testHelper.createBike("GIANT456", LocalDate.of(2022, 6, 15), 2500.0, 625.0, bikeModel, bikeOwner);
        var testBench = testHelper.createTestBench(bikeShop, LocalDate.of(2023, 3, 1), 2);
        var condition = testHelper.createBikeCondition();
        var createdTest = testHelper.createTest("TEST_FETCH_001", bike, testBench, technician, condition, 4.5, 2.8);

        // Act
        var retrievedTestOptional = sut.findByIdWithBike("TEST_FETCH_001");

        // Assert
        assertTrue(retrievedTestOptional.isPresent());
        var retrievedTest = retrievedTestOptional.get();
        assertEquals("TEST_FETCH_001", retrievedTest.getTestId());
        assertEquals("Giant", retrievedTest.getBike().getBikeModel().getBrand());
        assertEquals("Explore E+", retrievedTest.getBike().getBikeModel().getType());
        assertEquals("GIANT456", retrievedTest.getBike().getChassisNumber());
        assertEquals("owner@test.com", retrievedTest.getBike().getOwner().getEmail());
        assertEquals(4.5, retrievedTest.getHorizontalRange());
        assertEquals(2.8, retrievedTest.getVerticalRange());
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}

