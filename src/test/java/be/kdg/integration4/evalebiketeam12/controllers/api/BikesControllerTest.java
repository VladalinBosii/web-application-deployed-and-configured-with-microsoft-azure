package be.kdg.integration4.evalebiketeam12.controllers.api;

import be.kdg.integration4.evalebiketeam12.TestHelper;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class BikesControllerTest {
    @Autowired private MockMvc mockMvc;
    @Autowired private TestHelper testHelper;

    private Long bikeId;
    private Long ownerId;
    private Long technicianId;
    private Long otherTechnicianId;
    private Long modelId;

    @BeforeEach
    void setUp() {
        var owner = testHelper.createBikeOwner("owner@bikes.com", "Bike", "Owner", "owner123");
        var technician = testHelper.createTechnician("tech@bikes.com", "Tech", "User", "tech123");
        var otherTechnician = testHelper.createTechnician("othertech@bikes.com", "Other", "Tech", "othertech123");
        var model = testHelper.createBikeModel("BrandX", "MTB", Size.M, "Shimano", "Brushless", Powertrain.BELT, 300, 500, 400, 90);
        var bike = testHelper.createBike("CHSN1234", LocalDate.of(2024, 6, 1), 10.0, 100.0, model, owner);

        ownerId = owner.getId();
        technicianId = technician.getId();
        otherTechnicianId = otherTechnician.getId();
        modelId = model.getId();
        bikeId = bike.getId();
    }

    @AfterEach
    void tearDown() {
        testHelper.cleanUp();
    }

    @Test
    @WithMockUser(username = "admin@bikes.com", roles = {"SUPERADMIN"})
    void updateBike_ShouldFail_WhenAdmin() throws Exception {
        mockMvc.perform(patch("/api/bikes/{bikeId}", bikeId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                  {"chassisNumber": "CHSN5678", "productionDate": "2024-06-02", "mileage": 15.0, "accuCapacity": 90.0, "modelId": %d, "ownerId": %d}
                  """.formatted(modelId, ownerId)))
                .andExpect(status().isForbidden());
    }

    @Test
    void updateBike_ShouldFail_WhenNotAuthenticated() throws Exception {
        mockMvc.perform(patch("/api/bikes/{bikeId}", bikeId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                  {"chassisNumber": "CHSN5678", "productionDate": "2024-06-02", "mileage": 15.0, "accuCapacity": 90.0, "modelId": %d, "ownerId": %d}
                  """.formatted(modelId, ownerId)))
                .andExpect(status().isForbidden());
    }

}

