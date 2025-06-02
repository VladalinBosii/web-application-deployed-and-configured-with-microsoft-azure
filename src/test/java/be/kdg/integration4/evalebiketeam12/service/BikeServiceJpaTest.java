package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeModel;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import be.kdg.integration4.evalebiketeam12.repository.BikeModelRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeOwnerRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BikeServiceJpaTest {

    @Mock
    private BikeRepository bikeRepository;

    @Mock
    private BikeModelRepository bikeModelRepository;

    @Mock
    private BikeOwnerRepository bikeOwnerRepository;

    @InjectMocks
    private BikeServiceJpa bikeService;

    @Test
    void addBike_shouldReturnBike_whenModelAndOwnerExist() {
        long modelId = 1L;
        long ownerId = 2L;
        String chassisNumber = "CH001";
        LocalDate productionDate = LocalDate.of(2022, 1, 1);
        double mileage = 150.0;
        double accuCapacity = 450.0;

        BikeModel model = new BikeModel();
        model.setId(modelId);

        BikeOwner owner = new BikeOwner();
        owner.setId(ownerId);

        Bike savedBike = new Bike();
        savedBike.setChassisNumber(chassisNumber);
        savedBike.setProductionDate(productionDate);
        savedBike.setMileage(mileage);
        savedBike.setAccuCapacity(accuCapacity);
        savedBike.setBikeModel(model);
        savedBike.setOwner(owner);

        when(bikeModelRepository.findById(modelId)).thenReturn(Optional.of(model));
        when(bikeOwnerRepository.findById(ownerId)).thenReturn(Optional.of(owner));
        when(bikeRepository.save(any(Bike.class))).thenReturn(savedBike);

        // Act
        Optional<Bike> result = bikeService.addBike(chassisNumber, productionDate, mileage, accuCapacity, modelId, ownerId);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(chassisNumber, result.get().getChassisNumber());
        verify(bikeRepository).save(any(Bike.class));
    }

    @Test
    void addBike_shouldReturnEmpty_whenModelDoesNotExist() {
        // Arrange
        when(bikeModelRepository.findById(anyLong())).thenReturn(Optional.empty());

        // Act
        Optional<Bike> result = bikeService.addBike("CH001", LocalDate.now(), 100, 200, 1L, 2L);

        // Assert
        assertTrue(result.isEmpty());
        verify(bikeRepository, never()).save(any());
    }

    @Test
    void addBike_shouldReturnEmpty_whenOwnerDoesNotExist() {
        // Arrange
        BikeModel model = new BikeModel();
        model.setId(1L);
        when(bikeModelRepository.findById(1L)).thenReturn(Optional.of(model));
        when(bikeOwnerRepository.findById(2L)).thenReturn(Optional.empty());

        // Act
        Optional<Bike> result = bikeService.addBike("CH001", LocalDate.now(), 100, 200, 1L, 2L);

        // Assert
        assertTrue(result.isEmpty());
        verify(bikeRepository, never()).save(any());
    }

    @Test
    void getBikeWithBikeModelAndOwner_shouldReturnBike_whenExists() {
        // Arrange
        long bikeId = 1L;
        Bike bike = new Bike();
        bike.setId(bikeId);

        when(bikeRepository.findByIdWithBikeModelAndOwner(bikeId)).thenReturn(Optional.of(bike));

        // Act
        Optional<Bike> result = bikeService.getBikeWithBikeModelAndOwner(bikeId);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(bikeId, result.get().getId());
        verify(bikeRepository).findByIdWithBikeModelAndOwner(bikeId);
    }

    @Test
    void getBikeWithBikeModelAndOwner_shouldReturnEmpty_whenNotExists() {
        // Arrange
        long bikeId = 999L;
        when(bikeRepository.findByIdWithBikeModelAndOwner(bikeId)).thenReturn(Optional.empty());

        // Act
        Optional<Bike> result = bikeService.getBikeWithBikeModelAndOwner(bikeId);

        // Assert
        assertTrue(result.isEmpty());
        verify(bikeRepository).findByIdWithBikeModelAndOwner(bikeId);
    }

    @Test
    void getBikeWithBikeModel_shouldReturnBike_whenExists() {
        // Arrange
        long bikeId = 2L;
        Bike bike = new Bike();
        bike.setId(bikeId);

        when(bikeRepository.findByIdWithBikeModel(bikeId)).thenReturn(Optional.of(bike));

        // Act
        Optional<Bike> result = bikeService.getBikeWithBikeModel(bikeId);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(bikeId, result.get().getId());
        verify(bikeRepository).findByIdWithBikeModel(bikeId);
    }

    @Test
    void getBikeWithBikeModel_shouldReturnEmpty_whenNotExists() {
        // Arrange
        long bikeId = 999L;
        when(bikeRepository.findByIdWithBikeModel(bikeId)).thenReturn(Optional.empty());

        // Act
        Optional<Bike> result = bikeService.getBikeWithBikeModel(bikeId);

        // Assert
        assertTrue(result.isEmpty());
        verify(bikeRepository).findByIdWithBikeModel(bikeId);
    }

}