package be.kdg.integration4.evalebiketeam12.service;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestResult;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.*;
import be.kdg.integration4.evalebiketeam12.repository.TestRepository;
import be.kdg.integration4.evalebiketeam12.repository.TestResultRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;
// TODO use actual class instead of dto
@Service
public class ReportServiceImpl implements ReportService {
    private final TestResultRepository testResultRepository;
    private List<TestResult> cachedMeasurements;
    private final TestRepository testRepository;

    public ReportServiceImpl(TestResultRepository testResultRepository, TestRepository testRepository) {
        this.testResultRepository = testResultRepository;
        this.testRepository = testRepository;
    }

    //  manual upload (CSV)
    @Override
    public void parseAndCacheReport(MultipartFile file) throws Exception {
        this.cachedMeasurements = parseCsvMeasurements(file);
    }

    @Override
    public Test getCachedReport() {
        // Return a raw report with generalInfo = null
        Test test = new Test();
        test.setResults(cachedMeasurements);
        return test;
    }

    @Override
    public Test generateSummaryReport() {
        if (cachedMeasurements == null || cachedMeasurements.isEmpty()) {
            throw new IllegalStateException("No cached report available.");
        }
        return buildSummary(cachedMeasurements);
    }

    // Automatic generation (DB)
    @Override
    public Test loadReportFromDatabase(String testId) {
        //  Query results from DB
        List<TestResult> dbResults = testResultRepository.findByTestId(testId);
        if (dbResults.isEmpty()) {
            throw new RuntimeException("No test results found for test ID: " + testId);
        }
        //  Convert each DB row to TestMeasurementDto
        List<TestMeasurementDto> dtos = new ArrayList<>();
        for (TestResult r : dbResults) {
            dtos.add(new TestMeasurementDto(
                    r.getTimestamp(),
                    r.getBatteryVoltage(),
                    r.getBatteryCurrent(),
                    r.getBatteryCapacity(),
                    r.getBatteryTemperatureCelsius(),
                    r.isChargeStatus(),
                    r.getAssistanceLevel(),
                    r.getTorqueCrankNm(),
                    r.getBikeWheelSpeedKmh(),
                    r.getCadanceRpm(),
                    r.getEngineRpm(),
                    r.getEnginePowerWatt(),
                    r.getWheelPowerWatt(),
                    r.getRollTorque(),
                    r.getLoadcellN(),
                    r.getRolHz(),
                    r.getHorizontalInclination(),
                    r.getVerticalInclination(),
                    r.getLoadPower(),
                    r.isStatusPlug()
            ));
        }

        // Build the same summary logic
        ReportSummaryDto summary = buildSummary(dtos);
        TestResultSummaryDto generalInfo = convertSummaryToGeneral(summary);
        return new ReportDto(generalInfo, dtos);
    }

    @Override
    public boolean isAuthorized(String testId) {
        return switch (SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()){
            case "ROLE_SUPERADMIN" -> true;
            case "ROLE_ADMIN","ROLE_TECHNICIAN" -> testRepository.existsByIdAndEmployeeEmail(testId, SecurityContextHolder.getContext().getAuthentication().getName());
            case "ROLE_BIKEOWNER" -> testRepository.existsByIdAndBikeOwnerEmail(testId, SecurityContextHolder.getContext().getAuthentication().getName());
            default -> false;
        };
    }

    // Shared logic
    private ReportSummaryDto buildSummary(List<TestMeasurementDto> measurements) {
        double avgBatteryVoltage = calculateAverage(measurements, TestMeasurementDto::batteryVoltage);
        double avgBatteryCurrent = calculateAverage(measurements, TestMeasurementDto::batteryCurrent);
        double avgBatteryTemperature = calculateAverage(measurements, TestMeasurementDto::batteryTemperatureCelsius);
        double avgEnginePower = calculateAverage(measurements, TestMeasurementDto::enginePowerWatt);
        double avgBikeWheelSpeed = calculateAverage(measurements, TestMeasurementDto::bikeWheelSpeedKmh);
        double avgWheelPower = calculateAverage(measurements, TestMeasurementDto::wheelPowerWatt);

        double bikeHealthScore = Math.min(avgEnginePower / 240.0, 1.0) * 100;
        double batteryHealthScore = calculateBatteryHealthScore(measurements);

        return new ReportSummaryDto(
                avgBatteryVoltage,
                avgBatteryCurrent,
                avgBatteryTemperature,
                avgEnginePower,
                bikeHealthScore,
                batteryHealthScore,
                avgBikeWheelSpeed,
                avgWheelPower,
                measurements
        );
    }

    private TestResultSummaryDto convertSummaryToGeneral(ReportSummaryDto summary) {
        return new TestResultSummaryDto(
                summary.avgBatteryVoltage(),
                summary.avgBatteryCurrent(),
                summary.avgBatteryTemperature(),
                summary.avgEnginePower(),
                summary.bikeHealthScore(),
                summary.batteryHealthScore(),
                summary.avgBikeWheelSpeed(),
                summary.avgWheelPower()
        );
    }

    private double calculateAverage(List<TestMeasurementDto> measurements, ToDoubleFunction<TestMeasurementDto> mapper) {
        return measurements.stream().mapToDouble(mapper).average().orElse(Double.NaN);
    }

    private double calculateBatteryHealthScore(List<TestMeasurementDto> measurements) {
        double avgVoltage = calculateAverage(measurements, TestMeasurementDto::batteryVoltage);
        double avgCurrent = calculateAverage(measurements, TestMeasurementDto::batteryCurrent);
        double avgTemp = calculateAverage(measurements, TestMeasurementDto::batteryTemperatureCelsius);

        double optimalVoltage = 20.0;
        double optimalTempMin = 20.0;
        double optimalTempMax = 35.0;
        double optimalCurrent = 10.0;

        double voltageScore = Math.min(avgVoltage / optimalVoltage, 1.0);
        double tempScore = (avgTemp >= optimalTempMin && avgTemp <= optimalTempMax)
                ? 1.0
                : (avgTemp < optimalTempMin ? avgTemp / optimalTempMin : (optimalTempMax / avgTemp));
        double currentScore = avgCurrent <= optimalCurrent ? 1.0 : (optimalCurrent / avgCurrent);

        return (voltageScore * 0.4 + tempScore * 0.3 + currentScore * 0.3) * 100;
    }

    private List<TestResult> parseCsvMeasurements(MultipartFile file) throws Exception {
        List<TestResult> measurements = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");

        try (InputStream is = file.getInputStream();
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            String line;
            boolean isHeader = true;
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                String[] values = line.split(",");
                if (values.length < 19) {
                    System.out.println("Row skipped due to insufficient columns.");
                    continue;
                }

                try {
                    String timestampText = values[0].trim().replace("\"", "");
                    LocalDateTime timestamp = LocalDateTime.parse(timestampText, formatter);

                    TestResult ts = new TestResult();
                    ts.setTimestamp(timestamp);
                    ts.setBatteryVoltage(Double.parseDouble(values[1].trim()));
                    ts.setBatteryCurrent(Double.parseDouble(values[2].trim()));
                    ts.setBatteryCapacity(Double.parseDouble(values[3].trim()));
                    ts.setBatteryTemperatureCelsius(Double.parseDouble(values[4].trim()));
                    ts.setChargeStatus(Boolean.parseBoolean(values[5].trim()));
                    ts.setAssistanceLevel(Integer.parseInt(values[6].trim()));
                    ts.setTorqueCrankNm(Double.parseDouble(values[7].trim()));
                    ts.setBikeWheelSpeedKmh(Double.parseDouble(values[8].trim()));
                    ts.setCadanceRpm(Integer.parseInt(values[9].trim()));
                    ts.setEngineRpm(Integer.parseInt(values[10].trim()));
                    ts.setEnginePowerWatt(Double.parseDouble(values[11].trim()));
                    ts.setWheelPowerWatt(Double.parseDouble(values[12].trim()));
                    ts.setRollTorque(Double.parseDouble(values[13].trim()));
                    ts.setLoadcellN(Double.parseDouble(values[14].trim()));
                    ts.setRolHz(Double.parseDouble(values[15].trim()));
                    ts.setHorizontalInclination(Double.parseDouble(values[16].trim()));
                    ts.setVerticalInclination(Double.parseDouble(values[17].trim()));
                    ts.setLoadPower(Integer.parseInt(values[18].trim()));
                    ts.setStatusPlug(Boolean.parseBoolean(values[19].trim()));

                    measurements.add(ts);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return measurements;
    }
}
