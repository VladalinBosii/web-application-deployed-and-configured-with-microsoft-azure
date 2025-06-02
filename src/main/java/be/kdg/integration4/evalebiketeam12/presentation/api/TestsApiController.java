package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestDetailsDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestRequestDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestResponseDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeConditionMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import be.kdg.integration4.evalebiketeam12.service.TestService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/tests-api")
@PreAuthorize("hasRole('ROLE_TECHNICIAN')")
public class TestsApiController {

    @Value("${api.key}")
    private String apiKey;
    private final BikeService bikeService;
    private final TechnicianService technicianService;
    private final TestService testService;
    private final BikeConditionMapper bikeConditionMapper;

    private final RestTemplate restTemplate;

    public TestsApiController(BikeService bikeService, TechnicianService technicianService, TestService testService, BikeConditionMapper bikeConditionMapper, RestTemplate restTemplate) {
        this.bikeService = bikeService;
        this.technicianService = technicianService;

        this.testService = testService;
        this.bikeConditionMapper = bikeConditionMapper;
        this.restTemplate = restTemplate;
    }

    @PostMapping
    public ResponseEntity<TestResponseDTO> startTest(@RequestBody TestDetailsDTO request) {
        var optionalBike = bikeService.getBikeWithBikeModel(request.bikeId());

        if (optionalBike.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        var bike = optionalBike.get();
        var model = bike.getBikeModel();
        var bikeCondition = bikeConditionMapper.toBikeCondition(request.bikeCondition());
        var horizontalRange = request.horizontalRange();
        var verticalRange = request.verticalRange();
        Long testbench_id = Long.parseLong(request.testBench());
        Long technician_id = technicianService.getIdByEmail(SecurityContextHolder.getContext().getAuthentication().getName());
        var externalRequest = new TestRequestDTO(
                request.testType(),
                (int)bike.getAccuCapacity(),
                (int)model.getMaxSupport(),
                (int)model.getEnginePowerMax(),
                (int)model.getEnginePowerNominal(),
                (int)model.getEngineTorque()
        );

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);

        ResponseEntity<TestResponseDTO> response = restTemplate.exchange(
                "https://testbench.raoul.dev/api/test",
                HttpMethod.POST,
                new HttpEntity<>(externalRequest, headers),
                TestResponseDTO.class
        );

        var responseBody = response.getBody();
        if (responseBody == null || responseBody.id() == null) {
            return ResponseEntity.badRequest().build();
        }
        testService.saveTest(response.getBody().id(), bike.getId(), testbench_id, technician_id, bikeCondition, horizontalRange, verticalRange);
        return ResponseEntity.ok(responseBody);

    }
    @GetMapping("/{testId}")
    public ResponseEntity<TestResponseDTO> getStatus(@PathVariable String testId) {
        if (testId == null || testId.isEmpty()) {
            throw new IllegalArgumentException("Test ID is missing!");
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);

        ResponseEntity<TestResponseDTO> response = restTemplate.exchange(
                "https://testbench.raoul.dev/api/test/{testId}",
                HttpMethod.GET,
                new HttpEntity<>(headers),
                TestResponseDTO.class,
                testId
        );

        return ResponseEntity.ok(response.getBody());
    }

    @PostMapping("/{testId}")
    public ResponseEntity<Void> saveReport(@PathVariable String testId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);
        byte[] csv = restTemplate.exchange(
                "https://testbench.raoul.dev/api/test/" + testId + "/report",
                HttpMethod.GET,
                new HttpEntity<>(headers),
                byte[].class
        ).getBody();
        testService.saveTestResultsFromCsv(testId, csv);
        return ResponseEntity.noContent().build();
    }

}
