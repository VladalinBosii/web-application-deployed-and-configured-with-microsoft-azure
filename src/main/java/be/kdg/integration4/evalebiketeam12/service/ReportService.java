package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import org.springframework.web.multipart.MultipartFile;

public interface ReportService {
    void parseAndCacheReport(MultipartFile file) throws Exception;
    Test getCachedReport();
    Test generateSummaryReport();
    Test loadReportFromDatabase(String testId);
    boolean isAuthorized(String testId);
}




