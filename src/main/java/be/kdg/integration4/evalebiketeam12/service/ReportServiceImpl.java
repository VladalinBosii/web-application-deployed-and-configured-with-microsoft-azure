package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportSummaryDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestMeasurementDto;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.ToDoubleFunction;

@Service
public class ReportServiceImpl implements ReportService {


    private List<TestMeasurementDto> cachedMeasurements;

    @Override
    public void parseAndCacheReport(MultipartFile file) throws Exception {

        this.cachedMeasurements = parseCsvMeasurements(file);
    }

    @Override
    public ReportDto getCachedReport() {
        return new ReportDto(null, cachedMeasurements);
    }

    @Override
    public ReportSummaryDto generateSummaryReport() {
        if (cachedMeasurements == null || cachedMeasurements.isEmpty()) {
            throw new IllegalStateException("No cached report available.");
        }

        double avgBatteryVoltage = calculateAverage(cachedMeasurements, TestMeasurementDto::batteryVoltage);
        double avgBatteryCurrent = calculateAverage(cachedMeasurements, TestMeasurementDto::batteryCurrent);
        double avgBatteryTemperature = calculateAverage(cachedMeasurements, TestMeasurementDto::batteryTemperatureCelsius);
        double avgEnginePower = calculateAverage(cachedMeasurements, TestMeasurementDto::enginePowerWatt);
        double avgBikeWheelSpeed = calculateAverage(cachedMeasurements, TestMeasurementDto::bikeWheelSpeedKmh);
        double avgWheelPower = calculateAverage(cachedMeasurements, TestMeasurementDto::wheelPowerWatt);

        double bikeHealthScore = Math.min(avgEnginePower / 240.0, 1.0) * 100;
        double batteryHealthScore = calculateBatteryHealthScore(cachedMeasurements);

        return new ReportSummaryDto(
                avgBatteryVoltage,
                avgBatteryCurrent,
                avgBatteryTemperature,
                avgEnginePower,
                bikeHealthScore,
                batteryHealthScore,
                avgBikeWheelSpeed,
                avgWheelPower,
                cachedMeasurements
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
        double tempScore = (avgTemp >= optimalTempMin && avgTemp <= optimalTempMax) ? 1.0
                : (avgTemp < optimalTempMin ? avgTemp / optimalTempMin : optimalTempMax / avgTemp);
        double currentScore = avgCurrent <= optimalCurrent ? 1.0 : optimalCurrent / avgCurrent;

        return (voltageScore * 0.4 + tempScore * 0.3 + currentScore * 0.3) * 100;
    }

    private List<TestMeasurementDto> parseCsvMeasurements(MultipartFile file) throws Exception {
        List<TestMeasurementDto> measurements = new ArrayList<>();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");
        try (InputStream is = file.getInputStream();
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            String line;
            boolean isHeader = true;
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    System.out.println("Skipping header: " + line);
                    continue;
                }
                System.out.println("Reading row: " + line);
                String[] values = line.split(",");
                System.out.println("Split values: " + Arrays.toString(values));
                if (values.length < 19) {
                    System.out.println("Row skipped due to insufficient columns.");
                    continue;
                }
                try {
                    String timestampText = values[0].trim().replace("\"", "");
                    LocalDateTime timestamp = LocalDateTime.parse(timestampText, formatter);
                    TestMeasurementDto tm = new TestMeasurementDto(
                            timestamp,
                            Double.parseDouble(values[1].trim()),      // batteryVoltage
                            Double.parseDouble(values[2].trim()),      // batteryCurrent
                            Double.parseDouble(values[3].trim()),      // batteryCapacity
                            Double.parseDouble(values[4].trim()),      // batteryTemperatureCelsius
                            Boolean.parseBoolean(values[5].trim()),    // chargeStatus
                            Integer.parseInt(values[6].trim()),        // assistanceLevel
                            Double.parseDouble(values[7].trim()),      // torqueCrankNm
                            Double.parseDouble(values[8].trim()),      // bikeWheelSpeedKmh
                            Integer.parseInt(values[9].trim()),        // cadanceRpm
                            Integer.parseInt(values[10].trim()),       // engineRpm
                            Double.parseDouble(values[11].trim()),     // enginePowerWatt
                            Double.parseDouble(values[12].trim()),     // wheelPowerWatt
                            Double.parseDouble(values[13].trim()),     // rollTorque
                            Double.parseDouble(values[14].trim()),     // loadcellN
                            Double.parseDouble(values[15].trim()),     // rolHz
                            Double.parseDouble(values[16].trim()),     // horizontalInclination
                            Double.parseDouble(values[17].trim()),     // verticalInclination
                            Integer.parseInt(values[18].trim()),       // loadPower
                            Boolean.parseBoolean(values[19].trim())      // statusPlug
                    );
                    measurements.add(tm);
                } catch (Exception e) {
                    System.err.println("Error parsing row: " + line);
                    e.printStackTrace();
                }
            }
        }
        return measurements;
    }
}





