package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.service.CsvExportService;
import be.kdg.integration4.evalebiketeam12.service.TestService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(("/api/csvs"))
public class CsvsController {
    private final CsvExportService csvExportService;
    public CsvsController(CsvExportService csvExportService) {
        this.csvExportService = csvExportService;
    }

    @GetMapping("{testId}")
    public ResponseEntity<ByteArrayResource> getCsvDownload(@PathVariable String testId) {
        byte[] csv = csvExportService.exportTestResultsToCsv(testId);
        ByteArrayResource resource = new ByteArrayResource(csv);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(resource);
    }
}
