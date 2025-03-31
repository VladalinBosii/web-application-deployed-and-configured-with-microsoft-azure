package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportSummaryDto;
import org.springframework.web.multipart.MultipartFile;

public interface ReportService {
    void parseAndCacheReport(MultipartFile file) throws Exception;
    ReportDto getCachedReport();
    ReportSummaryDto generateSummaryReport();
    ReportDto loadReportFromDatabase(String testId);
    boolean isAuthorized(String testId);
}




