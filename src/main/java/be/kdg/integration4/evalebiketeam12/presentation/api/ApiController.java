package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestDetailsDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestRequestDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestResponseDTO;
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
@RequestMapping("/api/tests")
@PreAuthorize("hasRole('ROLE_TECHNICIAN')")
public class ApiController {

    @Value("${api.key}")
    private String apiKey;
    private final BikeService bikeService;
    private final TechnicianService technicianService;
    private final TestService testService;


    private final RestTemplate restTemplate = new RestTemplate();

    public ApiController(BikeService bikeService, TechnicianService technicianService, TestService testService) {
        this.bikeService = bikeService;
        this.technicianService = technicianService;

        this.testService = testService;
    }

    @PostMapping
    public ResponseEntity<TestResponseDTO> startTest(@RequestBody TestDetailsDTO request) {
        var optionalBike = bikeService.getBikeWithBikeModel(request.bikeId());

        if (optionalBike.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        var bike = optionalBike.get();
        var model = bike.getBikeModel();
        Long testbench_id = Long.parseLong(request.testBench());
        System.out.println("bench id is "+testbench_id);
        Long technician_id = technicianService.getIdByEmail(SecurityContextHolder.getContext().getAuthentication().getName());
        System.out.println("tech id is "+ technician_id);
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
        testService.saveTest(response.getBody().id(), bike.getId(), testbench_id, technician_id);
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

    @GetMapping("/{testId}/report")
    public ResponseEntity<Resource> getReport(@PathVariable String testId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);


        byte[] csv = restTemplate.exchange(
                "https://testbench.raoul.dev/api/test/" + testId + "/report",
                HttpMethod.GET,
                new HttpEntity<>(headers),
                byte[].class
        ).getBody();
        testService.saveTestResultsFromCsv(testId, csv);
        ByteArrayResource resource = new ByteArrayResource(csv);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(resource);

    }


}
