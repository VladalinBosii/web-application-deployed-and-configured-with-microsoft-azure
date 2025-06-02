package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeModel;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.FunctionalCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.TestType;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.VisualCondition;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeConditionDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestDetailsDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestResponseDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeConditionMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import be.kdg.integration4.evalebiketeam12.service.TestService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.client.RestTemplate;
import java.time.OffsetDateTime;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TestsApiControllerTest {

    @Mock
    private BikeService bikeService;

    @Mock
    private TechnicianService technicianService;

    @Mock
    private TestService testService;

    @Mock
    private BikeConditionMapper bikeConditionMapper;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private TestsApiController controller;

    private TestDetailsDTO testRequest;
    private Bike bike;
    private TestResponseDTO testResponse;

    private BikeConditionDto createValidBikeConditionDto() {
        return new BikeConditionDto(
                VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD,
                VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD,
                VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD,
                VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD, VisualCondition.GOOD,
                VisualCondition.GOOD, VisualCondition.GOOD,

                FunctionalCondition.WORKING,
                FunctionalCondition.WORKING,
                FunctionalCondition.WORKING,
                FunctionalCondition.WORKING,
                FunctionalCondition.WORKING,
                FunctionalCondition.WORKING,
                FunctionalCondition.WORKING,
                FunctionalCondition.WORKING,
                FunctionalCondition.WORKING,

                "Looks good overall"
        );
    }

    @BeforeEach
    void setUp() {

        controller = new TestsApiController(bikeService, technicianService, testService, bikeConditionMapper,restTemplate);
        controller = spy(controller);

        // Setup test data
        testRequest = new TestDetailsDTO(
                1L,
                "FULL_TEST",
                "1",
                createValidBikeConditionDto(),
                3,
                3
        );

        BikeModel bikeModel = new BikeModel();
        bikeModel.setMaxSupport(250);
        bikeModel.setEnginePowerMax(500);
        bikeModel.setEnginePowerNominal(350);
        bikeModel.setEngineTorque(40);

        bike = new Bike();
        bike.setId(1L);
        bike.setAccuCapacity(400);
        bike.setBikeModel(bikeModel);

        testResponse = new TestResponseDTO(
                "test-id-123",
                OffsetDateTime.now().plusHours(1),
                "RUNNING",
                TestType.FAST,
                400,
                250,
                500,
                350,
                40
        );

    }

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }


    @Test
    void startTest_WhenBikeNotFound_ShouldReturnNotFound() {
        when(bikeService.getBikeWithBikeModel(anyLong())).thenReturn(Optional.empty());

        ResponseEntity<TestResponseDTO> response = controller.startTest(testRequest);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(bikeService).getBikeWithBikeModel(testRequest.bikeId());
    }

    @Test
    void startTest_WhenExternalApiReturnsNullBody_ShouldReturnBadRequest() {
        // Mock authentication
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("technician@example.com");

        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);

        SecurityContextHolder.setContext(securityContext);

        when(bikeService.getBikeWithBikeModel(anyLong())).thenReturn(Optional.of(bike));
        when(technicianService.getIdByEmail(anyString())).thenReturn(1L);
        when(bikeConditionMapper.toBikeCondition(any())).thenReturn(new BikeCondition());

        ResponseEntity<TestResponseDTO> mockResponse = ResponseEntity.ok(null);
        when(restTemplate.exchange(
                eq("https://testbench.raoul.dev/api/test"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(TestResponseDTO.class))
        ).thenReturn(mockResponse);

        ResponseEntity<TestResponseDTO> response = controller.startTest(testRequest);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(testService, never()).saveTest(any(), any(), any(), any(), any(), anyDouble(), anyDouble());
    }

    @Test
    void startTest_WhenExternalApiReturnsNullId_ShouldReturnBadRequest() {
        // Mock authentication
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("technician@example.com");

        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);

        SecurityContextHolder.setContext(securityContext);

        when(bikeService.getBikeWithBikeModel(anyLong())).thenReturn(Optional.of(bike));
        when(technicianService.getIdByEmail(anyString())).thenReturn(1L);
        when(bikeConditionMapper.toBikeCondition(any())).thenReturn(new BikeCondition());

        TestResponseDTO invalidResponse = new TestResponseDTO(
                null, // null ID
                OffsetDateTime.now(),
                "RUNNING",
                TestType.FAST,
                400,
                250,
                500,
                350,
                40
        );
        ResponseEntity<TestResponseDTO> mockResponse = ResponseEntity.ok(invalidResponse);
        when(restTemplate.exchange(
                anyString(),
                any(),
                any(),
                eq(TestResponseDTO.class))
        ).thenReturn(mockResponse);

        ResponseEntity<TestResponseDTO> response = controller.startTest(testRequest);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(testService, never()).saveTest(any(), any(), any(), any(), any(),anyDouble(),anyDouble());
    }

    @Test
    void startTest_WhenSuccessful_ShouldReturnTestResponseAndSaveTest() {
        // Mock authentication
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("technician@example.com");

        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);

        SecurityContextHolder.setContext(securityContext);

        when(bikeService.getBikeWithBikeModel(anyLong())).thenReturn(Optional.of(bike));
        when(technicianService.getIdByEmail(anyString())).thenReturn(1L);
        when(bikeConditionMapper.toBikeCondition(any())).thenReturn(new BikeCondition());

        ResponseEntity<TestResponseDTO> mockResponse = ResponseEntity.ok(testResponse);
        when(restTemplate.exchange(
                eq("https://testbench.raoul.dev/api/test"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(TestResponseDTO.class))
        ).thenReturn(mockResponse);

        ResponseEntity<TestResponseDTO> response = controller.startTest(testRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(testResponse, response.getBody());

        // Verify service calls
        verify(testService).saveTest(
                eq(testResponse.id()),
                eq(bike.getId()),
                eq(Long.parseLong(testRequest.testBench())),
                eq(1L),
                any(BikeCondition.class),
                eq(testRequest.horizontalRange()),
                eq(testRequest.verticalRange())
        );
    }

}