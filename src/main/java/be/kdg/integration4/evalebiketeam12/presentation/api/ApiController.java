package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestRequest;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.io.InputStream;

@RestController
@RequestMapping("/api/tests")
public class ApiController {

    @Value("${api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping
    public ResponseEntity<TestResponse> startTest(@RequestBody TestRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);

        ResponseEntity<TestResponse> response = restTemplate.exchange(
                "https://testbench.raoul.dev/api/test",
                HttpMethod.POST,
                new HttpEntity<>(request, headers),
                TestResponse.class
        );

        TestResponse responseBody = response.getBody();
        if (responseBody == null || responseBody.id() == null) {
            return ResponseEntity.badRequest().build();
        }

        System.out.println("Extracted Test ID: " + responseBody.id()); // Debugging step

        return ResponseEntity.ok(responseBody);
    }

    @GetMapping("/{testId}")
    public ResponseEntity<TestResponse> getStatus(@PathVariable String testId) {
        if (testId == null || testId.isEmpty()) {
            throw new IllegalArgumentException("Test ID is missing!");
        }
        System.out.println("test id is " + testId);


        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);

        ResponseEntity<TestResponse> response = restTemplate.exchange(
                "https://testbench.raoul.dev/api/test/{testId}", // ✅ Correct expansion
                HttpMethod.GET,
                new HttpEntity<>(headers),
                TestResponse.class,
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

        ByteArrayResource resource = new ByteArrayResource(csv);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(resource);
    }
}
