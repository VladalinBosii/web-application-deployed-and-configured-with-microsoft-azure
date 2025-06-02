package be.kdg.integration4.evalebiketeam12.controllers.api;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.presentation.api.BikeShopsController;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateBikeShopDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeShopListMapper;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeShopMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeShopService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
class BikeShopControllerUnitTest {
    @Autowired
    private BikeShopsController sut;

    @MockitoBean
    private BikeShopService bikeShopService;

    @MockitoBean
    private BikeShopMapper bikeShopMapper;

    @MockitoBean
    private BikeShopListMapper bikeShopListMapper;

    @Test
    void findAll_ShouldReturnNoContent_WhenNoShopsExist() {
        // Arrange
        given(bikeShopService.getAllBikeShops()).willReturn(Collections.emptyList());

        // Act
        var response = sut.findAll();

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
    }


    @Test
    @WithMockUser(roles = {"SUPERADMIN"})
    void updateBikeShop_ShouldReturnNoContent_WhenUpdateSuccessful() {
        // Arrange
        var updateDto = new UpdateBikeShopDto("Test Shop", "Test City", "Test Country");
        given(bikeShopService.changeBikeShop(1L, updateDto.name(), updateDto.city(), updateDto.country()))
                .willReturn(true);

        // Act
        var response = sut.updateBikeShop(1L, updateDto);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(bikeShopService).changeBikeShop(1L, updateDto.name(), updateDto.city(), updateDto.country());
    }

    @Test
    @WithMockUser(roles = {"SUPERADMIN"})
    void updateBikeShop_ShouldReturnOk_WhenUpdateUnsuccessful() {
        // Arrange
        var updateDto = new UpdateBikeShopDto("Test Shop", "Test City", "Test Country");
        given(bikeShopService.changeBikeShop(1L, updateDto.name(), updateDto.city(), updateDto.country()))
                .willReturn(false);

        // Act
        var response = sut.updateBikeShop(1L, updateDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    @WithMockUser(roles = {"SUPERADMIN"})
    void createBikeShop_ShouldReturnCreated_WhenSuccessful() {
        // Arrange
        var newShopDto = new UpdateBikeShopDto("New Shop", "New City", "New Country");
        var createdShop = new BikeShop();
        var expectedDto = bikeShopMapper.toBikeShopDto(createdShop);

        given(bikeShopService.addBikeShop(newShopDto.name(), newShopDto.city(), newShopDto.country()))
                .willReturn(Optional.of(createdShop));
        given(bikeShopMapper.toBikeShopDto(createdShop)).willReturn(expectedDto);

        // Act
        var response = sut.createBikeShop(newShopDto);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(expectedDto, response.getBody());
    }

    @Test
    @WithMockUser(roles = {"SUPERADMIN"})
    void createBikeShop_ShouldReturnBadRequest_WhenUnsuccessful() {
        // Arrange
        var newShopDto = new UpdateBikeShopDto("New Shop", "New City", "New Country");
        given(bikeShopService.addBikeShop(newShopDto.name(), newShopDto.city(), newShopDto.country()))
                .willReturn(Optional.empty());

        // Act
        var response = sut.createBikeShop(newShopDto);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    @WithMockUser(roles = {"SUPERADMIN"})
    void searchBikeShops_ShouldReturnNoContent_WhenNoResults() {
        // Arrange
        String searchValue = "test";
        given(bikeShopService.searchBikeShopsByCountryOrCity(searchValue))
                .willReturn(Collections.emptyList());

        // Act
        var response = sut.searchBikeShops(searchValue);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void getAvailableShopNames_ShouldReturnShopNames() {
        // Arrange
        var expectedNames = List.of("Shop1", "Shop2");
        given(bikeShopService.getAllBikeShopsByName()).willReturn(expectedNames);

        // Act
        var response = sut.getAvailableShopNames();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expectedNames, response.getBody());
    }
}