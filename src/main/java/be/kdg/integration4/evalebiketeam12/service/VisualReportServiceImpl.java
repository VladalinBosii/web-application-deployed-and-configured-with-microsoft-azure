package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestResult;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TimeSeriesDto;
import be.kdg.integration4.evalebiketeam12.repository.TestResultRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class VisualReportServiceImpl implements VisualReportService {

    private final TestResultRepository testResultRepository;

    public VisualReportServiceImpl(TestResultRepository testResultRepository) {
        this.testResultRepository = testResultRepository;
    }

    @Override
    public List<TimeSeriesDto> getTimeSeriesData(String testId, List<String> metrics, String mode, Duration interval) {
        if (metrics == null || metrics.isEmpty()){
            throw new IllegalArgumentException("At least one metric must be specified");
        }

        if (!Arrays.asList("raw","normalized").contains(mode.toLowerCase())){
            throw new IllegalArgumentException("Mode must be one of 'raw' or 'normalized'");
        }
        List<TestResult> rawResults = testResultRepository.findByTestId(testId);

        Map<LocalDateTime, List<TestResult>> groupedResults = groupByInterval(rawResults,interval);

        List<TimeSeriesDto> results = new ArrayList<>();

        for (Map.Entry<LocalDateTime, List<TestResult>> entry : groupedResults.entrySet()) {
            Map<String,Double> valueMap = new HashMap<>();

            for (String metric : metrics) {
            double avg = computeAverage(entry.getValue(), metric);
            valueMap.put(metric, avg);
            }

            if ("normalized".equalsIgnoreCase(mode)) {
                valueMap = normalize(valueMap);
            }

            results.add(new TimeSeriesDto(entry.getKey(), valueMap));
        }
        results.sort(Comparator.comparing(TimeSeriesDto::timestamp));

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
            case "batteryTemperatureCelsius" -> result.getBatteryTemperatureCelsius();
            case "torqueCrankNm" -> result.getTorqueCrankNm();
            case "batteryCapacity" -> result.getBatteryCapacity();
            case "bikeWheelSpeedKmh" -> result.getBikeWheelSpeedKmh();
            case "cadanceRpm" -> result.getCadanceRpm();
            case "engineRpm" -> result.getEngineRpm();
            case "rolHz" -> result.getRolHz();
            case "horizontalInclination" -> result.getHorizontalInclination();
            case "verticalInclination" -> result.getVerticalInclination();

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
