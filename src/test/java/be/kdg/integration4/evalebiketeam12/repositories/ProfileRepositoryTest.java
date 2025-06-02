package be.kdg.integration4.evalebiketeam12.repositories;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import org.springframework.boot.test.context.SpringBootTest;import be.kdg.integration4.evalebiketeam12.TestHelper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;
import org.junit.jupiter.api.function.Executable;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class ProfileRepositoryTest {
    @Autowired
    private ProfileRepository sut;

    @Autowired
    private TestHelper testHelper;

    @Test
    void shouldNotAllowDuplicateEmails() {
        // Arrange
        testHelper.createAdmin("duplicate@test.com", "First", "Admin", "password1");

        // Act
        Executable action = () -> testHelper.createTechnician("duplicate@test.com", "Second", "Tech", "password2");

        // Assert
        assertThrows(DataIntegrityViolationException.class, action);
    }

    @Test
    void shouldEnforceNotNullConstraintsOnProfile() {
        // Arrange
        var admin = new Admin();
        admin.setFirstName("Test");
        admin.setLastName("User");
        // Intentionally not setting email (which should be required)

        // Act
        Executable action = () -> sut.save(admin);

        // Assert
        assertThrows(DataIntegrityViolationException.class, action);
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}


