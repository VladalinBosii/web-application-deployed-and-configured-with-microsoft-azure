package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeModel;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class BikesControllerTest {
    @Autowired
    private BikesController controller;

    @MockitoBean
    private BikeService bikeService;

    @MockitoBean
    private BikeMapper bikeMapper;


    @Test
    @WithMockUser(roles = "TECHNICIAN")
    void shouldCreateBike() {
        // Arrange

        final LocalDate testDate = LocalDate.of(2020, 1, 1);
        final BikeModel bikeModel = new BikeModel();
        bikeModel.setId(1L);
        bikeModel.setBrand("BrandC");
        bikeModel.setType("City");
        bikeModel.setBikeSize(Size.S);
        bikeModel.setGearType("Electric");
        bikeModel.setEngineType("Hybrid");
        bikeModel.setPowertrain(Powertrain.BELT);
        bikeModel.setMaxSupport(250);
        bikeModel.setEnginePowerMax(300);
        bikeModel.setEnginePowerNominal(200);
        bikeModel.setEngineTorque(60);

        final BikeOwner owner = new BikeOwner();
        owner.setId(1L);
        owner.setFirstName("Chris");
        owner.setLastName("Evans");
        owner.setEmail("evans@example.com");
        owner.setPassword("pass123");

        final NewBikeDto dto = new NewBikeDto("CH123", testDate, 200, 400, bikeModel.getId(), owner.getId());


        when(bikeService.addBike("CH123", testDate, 200, 400, 1L, 1L))
                .thenAnswer(answer -> {
                    final Bike bike = new Bike();
                    bike.setChassisNumber(answer.getArgument(0));
                    bike.setProductionDate(answer.getArgument(1));
                    bike.setMileage(answer.getArgument(2));
                    bike.setAccuCapacity(answer.getArgument(3));
                    bike.setBikeModel(bikeModel);
                    bike.setOwner(owner);
                    // Set other necessary fields
                    return Optional.of(bike);
                });

        when(bikeMapper.toBikeDto(any(Bike.class)))
                .thenAnswer(answer -> {
                    Bike bike = answer.getArgument(0);
                    return new BikeDto(
                            1L,
                            bike.getChassisNumber(),
                            bike.getProductionDate(),
                            bike.getMileage(),
                            bike.getAccuCapacity(),
                            "TestBrand",
                            "TestType",
                            Size.S,
                            "TestGear",
                            "TestEngine",
                            Powertrain.BELT,
                            250,
                            300,
                            200,
                            60,
                            "Test",
                            "User",
                            "test@example.com"
                    );
                });
        final var response = controller.createBike(dto);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("CH123", response.getBody().chassisNumber());
        assertEquals(testDate, response.getBody().productionDate());
        verify(bikeService).addBike("CH123", testDate, 200, 400, 1L, 1L);
    }

}