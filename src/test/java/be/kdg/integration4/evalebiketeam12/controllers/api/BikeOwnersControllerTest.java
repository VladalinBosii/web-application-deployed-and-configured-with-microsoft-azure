package be.kdg.integration4.evalebiketeam12.controllers.api;

import be.kdg.integration4.evalebiketeam12.TestHelper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class BikeOwnersControllerTest {
    @Autowired private MockMvc mockMvc;
    @Autowired private TestHelper testHelper;

    private BikeOwner owner, otherOwner, admin;

    @BeforeEach
    void setUp() {
        owner = testHelper.createBikeOwner("owner@bikes.com", "Bike", "Owner", "owner123");
        otherOwner = testHelper.createBikeOwner("other@bikes.com", "Other", "User", "other123");

    }

    @AfterEach
    void tearDown() {
        testHelper.cleanUp();
    }

    @Test
    @WithMockUser(username = "other@bikes.com", roles = {"BIKEOWNER"})
    void updateBikeOwner_ShouldFail_WhenNotOwnerOrAdmin() throws Exception {
        mockMvc.perform(patch("/api/bikeOwners/{id}", owner.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                  {"email":"owner@bikes.com","firstName":"ShouldFail","lastName":"ShouldFail"}
                  """))
                .andExpect(status().isForbidden());
    }

    @Test
    void updateBikeOwner_ShouldFail_WhenNotAuthenticated() throws Exception {
        mockMvc.perform(patch("/api/bikeOwners/{id}", owner.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                  {"email":"owner@bikes.com","firstName":"ShouldFail","lastName":"ShouldFail"}
                  """))
                .andExpect(status().isForbidden());
    }

}

