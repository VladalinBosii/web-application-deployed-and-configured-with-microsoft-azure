package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestResult;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TimeSeriesDto;
import be.kdg.integration4.evalebiketeam12.repository.TestResultRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class VisualReportServiceImpl implements VisualReportService {

    private final TestResultRepository testResultRepository;

    public VisualReportServiceImpl(TestResultRepository testResultRepository) {
        this.testResultRepository = testResultRepository;
    }

    @Override
    public List<TimeSeriesDto> getTimeSeriesData(String testId, List<String> metrics, String mode, Duration interval) {
        List<TestResult> rawResults = testResultRepository.findByTestId(testId);

        Map<LocalDateTime, List<TestResult>> groupedResults = new HashMap<>();

        List<TimeSeriesDto> results = new ArrayList<>();

        for (Map.Entry<LocalDateTime, List<TestResult>> entry : groupedResults.entrySet()) {
            LocalDateTime roundedTimestamp = entry.getKey();
            List<TestResult> group = entry.getValue();
            Map<String, Double> valueMap = new HashMap<>();
            for (String metric : metrics) {
                double avg = computeAverage(group, metric); // e.g. "enginePowerWatt"
                valueMap.put(metric, avg);
            }

            if ("normalized".equalsIgnoreCase(mode)) {
                valueMap = normalize(valueMap);
            }

            results.add(new TimeSeriesDto(roundedTimestamp, valueMap));
        }

        return results;
    }

    private Map<LocalDateTime, List<TestResult>> groupByInterval(List<TestResult> results, Duration interval) {
        return results.stream()
                .collect(Collectors.groupingBy(r -> truncateToInterval(r.getTimestamp(), interval)));
    }

    private LocalDateTime truncateToInterval(LocalDateTime timestamp, Duration interval) {
        long seconds = interval.getSeconds();
        long truncated = (timestamp.toEpochSecond(ZoneOffset.UTC) / seconds) * seconds;
        return LocalDateTime.ofEpochSecond(truncated, 0, ZoneOffset.UTC);
    }

    private double computeAverage(List<TestResult> results, String metric) {
        return results.stream()
                .mapToDouble(r -> extractMetricValue(r, metric))
                .average()
                .orElse(0.0);
    }

    private double extractMetricValue(TestResult result, String metric) {
        return switch (metric) {
            case "batteryVoltage" -> result.getBatteryVoltage();
            case "batteryCurrent" -> result.getBatteryCurrent();
            case "enginePowerWatt" -> result.getEnginePowerWatt();
            case "wheelPowerWatt" -> result.getWheelPowerWatt();
            // Add more cases as needed
            default -> throw new IllegalArgumentException("Unknown metric: " + metric);
        };
    }

    private Map<String, Double> normalize(Map<String, Double> values) {
        // Normalize values to 0-1 range within the timestamp
        double max = values.values().stream().mapToDouble(Double::doubleValue).max().orElse(1);
        double min = values.values().stream().mapToDouble(Double::doubleValue).min().orElse(0);
        double range = max - min == 0 ? 1 : max - min;

        return values.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> (e.getValue() - min) / range
                ));
    }
}
