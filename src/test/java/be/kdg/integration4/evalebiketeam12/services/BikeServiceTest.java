package be.kdg.integration4.evalebiketeam12.services;

import be.kdg.integration4.evalebiketeam12.TestHelper;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.*;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class BikeServiceTest {
    @Autowired
    private BikeService sut;

    @Autowired
    private TestHelper testHelper;

    @Test
    void shouldAddBikeSuccessfully() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("BikeService Shop", "Ghent", "Belgium");
        var bikeOwner = testHelper.createBikeOwner("bikeowner@service.com", "Service", "Owner", "password");
        var bikeModel = testHelper.createBikeModel("Cannondale", "SystemSix", Size.L, "12-speed",
                "Shimano", Powertrain.REAR_HUB, 350.0, 750.0, 600.0, 90.0);
        String chassisNumber = "CANNONDALE123";
        LocalDate productionDate = LocalDate.of(2023, 5, 15);
        double mileage = 500.0;
        double accuCapacity = 750.0;

        // Act
        var bikeOptional = sut.addBike(chassisNumber, productionDate, mileage, accuCapacity,
                bikeModel.getId(), bikeOwner.getId());

        // Assert
        assertTrue(bikeOptional.isPresent());
        var bike = bikeOptional.get();
        assertTrue(bike.getId() > 0);
        assertEquals(chassisNumber, bike.getChassisNumber());
        assertEquals(productionDate, bike.getProductionDate());
        assertEquals(mileage, bike.getMileage());
        assertEquals(accuCapacity, bike.getAccuCapacity());
        assertEquals(bikeModel.getId(), bike.getBikeModel().getId());
        assertEquals(bikeOwner.getId(), bike.getOwner().getId());
    }

    @Test
    void shouldReturnEmptyWhenBikeModelNotFound() {
        // Arrange
        var bikeOwner = testHelper.createBikeOwner("bikeowner@service.com", "Service", "Owner", "password");
        long nonExistentBikeModelId = 99999L;

        // Act
        var bikeOptional = sut.addBike("CHASSIS123", LocalDate.now(), 0.0, 500.0,
                nonExistentBikeModelId, bikeOwner.getId());

        // Assert
        assertTrue(bikeOptional.isEmpty());
    }

    @Test
    void shouldReturnEmptyWhenBikeOwnerNotFound() {
        // Arrange
        var bikeModel = testHelper.createBikeModel("Cannondale", "SystemSix", Size.L, "12-speed",
                "Shimano", Powertrain.REAR_HUB, 350.0, 750.0, 600.0, 90.0);
        long nonExistentBikeOwnerId = 99999L;

        // Act
        var bikeOptional = sut.addBike("CHASSIS123", LocalDate.now(), 0.0, 500.0,
                bikeModel.getId(), nonExistentBikeOwnerId);

        // Assert
        assertTrue(bikeOptional.isEmpty());
    }

    @Test
    void shouldGetBikeWithBikeModelAndOwner() {
        // Arrange
        var bikeShop = testHelper.createBikeShop("BikeService Shop", "Ghent", "Belgium");
        var bikeOwner = testHelper.createBikeOwner("bikeowner@service.com", "Service", "Owner", "password");
        var bikeModel = testHelper.createBikeModel("Cannondale", "SystemSix", Size.L, "12-speed",
                "Shimano", Powertrain.REAR_HUB, 350.0, 750.0, 600.0, 90.0);
        var createdBike = sut.addBike("FETCH_TEST_123", LocalDate.of(2023, 3, 10), 1200.0, 600.0,
                bikeModel.getId(), bikeOwner.getId());
        assertTrue(createdBike.isPresent());

        // Act
        var retrievedBikeOptional = sut.getBikeWithBikeModelAndOwner(createdBike.get().getId());

        // Assert
        assertTrue(retrievedBikeOptional.isPresent());
        var retrievedBike = retrievedBikeOptional.get();
        assertEquals("FETCH_TEST_123", retrievedBike.getChassisNumber());
        assertEquals("Cannondale", retrievedBike.getBikeModel().getBrand());
        assertEquals("SystemSix", retrievedBike.getBikeModel().getType());
        assertEquals("bikeowner@service.com", retrievedBike.getOwner().getEmail());
        assertEquals(1200.0, retrievedBike.getMileage());
    }

    @Test
    void shouldReturnEmptyWhenBikeNotFoundById() {
        // Arrange
        long nonExistentBikeId = 99999L;

        // Act
        var bikeOptional = sut.getBikeWithBikeModelAndOwner(nonExistentBikeId);

        // Assert
        assertTrue(bikeOptional.isEmpty());
    }
    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}
