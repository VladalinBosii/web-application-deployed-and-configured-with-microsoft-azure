package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.util.List;

public record ReportDto(
        TestResultSummaryDto generalInfo,
        List<TestMeasurementDto> measurements) { }


