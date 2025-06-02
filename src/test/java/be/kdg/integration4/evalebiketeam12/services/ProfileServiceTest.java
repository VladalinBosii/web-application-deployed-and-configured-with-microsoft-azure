package be.kdg.integration4.evalebiketeam12.services;

import be.kdg.integration4.evalebiketeam12.TestHelper;
import be.kdg.integration4.evalebiketeam12.service.ProfileService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class ProfileServiceTest {
    @Autowired
    private ProfileService sut;

    @Autowired
    private TestHelper testHelper;

    @Test
    void shouldAddBikeShopEmployeeWithAdminRoleSuccessfully() {
        // Arrange
        String email = "newadmin@test.com";
        String firstName = "New";
        String lastName = "Admin";
        String password = "password123";
        String role = "ADMIN";

        // Act
        var profileOptional = sut.addBikeShopEmployee(email, firstName, lastName, password, role);

        // Assert
        assertTrue(profileOptional.isPresent());
        var profile = profileOptional.get();
        assertTrue(profile instanceof be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin);
        assertEquals(email, profile.getEmail());
        assertEquals(firstName, profile.getFirstName());
        assertEquals(lastName, profile.getLastName());
        assertNotNull(profile.getPassword());
    }

    @Test
    void shouldAddBikeShopEmployeeWithTechnicianRoleSuccessfully() {
        // Arrange
        String email = "newtechnician@test.com";
        String firstName = "New";
        String lastName = "Technician";
        String password = "password123";
        String role = "TECHNICIAN";

        // Act
        var profileOptional = sut.addBikeShopEmployee(email, firstName, lastName, password, role);

        // Assert
        assertTrue(profileOptional.isPresent());
        var profile = profileOptional.get();
        assertTrue(profile instanceof be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician);
        assertEquals(email, profile.getEmail());
        assertEquals(firstName, profile.getFirstName());
        assertEquals(lastName, profile.getLastName());
    }

    @Test
    void shouldThrowExceptionForInvalidRole() {
        // Arrange
        String email = "invalid@test.com";
        String firstName = "Invalid";
        String lastName = "Role";
        String password = "password123";
        String invalidRole = "INVALID_ROLE";

        // Act & Assert
        var exception = assertThrows(IllegalArgumentException.class,
                () -> sut.addBikeShopEmployee(email, firstName, lastName, password, invalidRole));
        assertEquals("Invalid role: INVALID_ROLE", exception.getMessage());
    }

    @Test
    void shouldChangeProfileSuccessfully() {
        // Arrange
        var existingProfile = testHelper.createAdmin("existing@test.com", "Existing", "Admin", "password");
        String newEmail = "updated@test.com";
        String newFirstName = "Updated";
        String newLastName = "Admin";

        // Act
        boolean result = sut.changeProfile(existingProfile.getId(), newEmail, newFirstName, newLastName);

        // Assert
        assertTrue(result);
        var updatedProfileOptional = sut.getProfile(existingProfile.getId());
        assertTrue(updatedProfileOptional.isPresent());
        var updatedProfile = updatedProfileOptional.get();
        assertEquals(newEmail, updatedProfile.getEmail());
        assertEquals(newFirstName, updatedProfile.getFirstName());
        assertEquals(newLastName, updatedProfile.getLastName());
    }

    @Test
    void shouldReturnFalseWhenProfileNotFoundForChange() {
        // Arrange
        long nonExistentProfileId = 99999L;

        // Act
        boolean result = sut.changeProfile(nonExistentProfileId, "test@email.com", "Test", "User");

        // Assert
        assertFalse(result);
    }

    @Test
    void shouldGetProfileByEmailSuccessfully() {
        // Arrange
        var existingProfile = testHelper.createBikeOwner("find@test.com", "Find", "Me", "password");

        // Act
        var profileOptional = sut.getProfileByEmail("find@test.com");

        // Assert
        assertTrue(profileOptional.isPresent());
        var profile = profileOptional.get();
        assertEquals(existingProfile.getId(), profile.getId());
        assertEquals("find@test.com", profile.getEmail());
        assertEquals("Find", profile.getFirstName());
        assertEquals("Me", profile.getLastName());
    }

    @Test
    void shouldReturnEmptyWhenProfileNotFoundByEmail() {
        // Arrange
        String nonExistentEmail = "nonexistent@test.com";

        // Act
        var profileOptional = sut.getProfileByEmail(nonExistentEmail);

        // Assert
        assertTrue(profileOptional.isEmpty());
    }

    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}

