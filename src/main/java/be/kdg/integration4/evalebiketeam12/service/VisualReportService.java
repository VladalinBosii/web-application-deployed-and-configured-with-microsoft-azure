package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TimeSeriesDto;

import java.time.Duration;
import java.util.List;

public interface VisualReportService {

    List<TimeSeriesDto> getTimeSeriesData(String testId, List<String> metrics, String mode, Duration interval);
}
