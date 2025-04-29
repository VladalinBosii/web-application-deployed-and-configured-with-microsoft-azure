package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import be.kdg.integration4.evalebiketeam12.service.CsvService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@RestController
@RequestMapping(("/api/csvs"))
public class CsvsController {
    private final CsvService csvServiceJpa;
    public CsvsController(CsvService csvServiceJpa) {
        this.csvServiceJpa = csvServiceJpa;
    }

    @GetMapping("{testId}")
    public ResponseEntity<ByteArrayResource> getCsvDownload(@PathVariable String testId) {
        byte[] csv = csvServiceJpa.getCsvFromTestId(testId);
        ByteArrayResource resource = new ByteArrayResource(csv);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(resource);
    }
    @PostMapping
    public ResponseEntity<ReportDto> visualizeCsvReport(@RequestParam("file") MultipartFile file) {
        try{
            Optional<Test> optionalTest = csvServiceJpa.getTestFromCsv(file);
        if (optionalTest.isPresent()) {
            Test test = optionalTest.get();
        }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
