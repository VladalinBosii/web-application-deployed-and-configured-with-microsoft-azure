package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.time.LocalDateTime;
import java.util.Map;

public record TimeSeriesDto(
        LocalDateTime timestamp,
        Map<String, Double> values
) {
}
