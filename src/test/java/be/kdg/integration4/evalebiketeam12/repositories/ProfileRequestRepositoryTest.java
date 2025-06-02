package be.kdg.integration4.evalebiketeam12.repositories;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRequestRepository;
import org.springframework.boot.test.context.SpringBootTest;import be.kdg.integration4.evalebiketeam12.TestHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.junit.jupiter.api.function.Executable;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class ProfileRequestRepositoryTest {
    @Autowired
    private ProfileRequestRepository sut;

    @Autowired
    private TestHelper testHelper;

    @Test
    void shouldFindRequestsByProfileType() {
        // Arrange
        var technician1 = testHelper.createTechnician("tech1@test.com", "Tech1", "User", "password");
        var technician2 = testHelper.createTechnician("tech2@test.com", "Tech2", "User", "password");
        var admin = testHelper.createAdmin("admin@test.com", "Admin", "User", "password");

        testHelper.createProfileRequest(technician1, LocalDateTime.now().minusDays(1));
        testHelper.createProfileRequest(technician2, LocalDateTime.now());
        testHelper.createProfileRequest(admin, LocalDateTime.now().minusHours(2));

        // Act
        var technicianRequests = sut.findAllWithTechnician();
        var adminRequests = sut.findAllWithAdmin();

        // Assert
        assertEquals(2, technicianRequests.size());
        assertEquals(1, adminRequests.size());
        assertTrue(technicianRequests.stream().allMatch(pr -> pr.getProfile() instanceof Technician));
        assertTrue(adminRequests.stream().allMatch(pr -> pr.getProfile() instanceof Admin));
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}
