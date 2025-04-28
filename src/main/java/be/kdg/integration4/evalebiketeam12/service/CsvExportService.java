package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestResult;
import be.kdg.integration4.evalebiketeam12.repository.TestResultRepository;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class CsvExportService {
    private final TestResultRepository testResultRepository;

    public CsvExportService(TestResultRepository testResultRepository) {
        this.testResultRepository = testResultRepository;
    }

    public byte[] exportTestResultsToCsv(String testId) {
        List<TestResult> results = testResultRepository.findByTestId(testId);
        return CsvExporter.exportToCsv(results);
    }
    public static class CsvExporter {
        private static final String CSV_HEADER = "timestamp,batteryVoltage,batteryCurrent,batteryCapacity,batteryTemperatureCelsius,chargeStatus,assistanceLevel,torqueCrankNm,bikeWheelSpeedKmh,cadanceRpm,engineRpm,enginePowerWatt,wheelPowerWatt,rollTorque,loadcellN,rolHz,horizontalInclination,verticalInclination,loadPower,statusPlug";

        public static byte[] exportToCsv(List<TestResult> results) {
            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                 PrintWriter writer = new PrintWriter(outputStream)) {

                writer.println(CSV_HEADER);

                DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

                for (TestResult result : results) {
                    writer.println(String.join(",",
                            result.getTimestamp().format(formatter),
                            String.valueOf(result.getBatteryVoltage()),
                            String.valueOf(result.getBatteryCurrent()),
                            String.valueOf(result.getBatteryCapacity()),
                            String.valueOf(result.getBatteryTemperatureCelsius()),
                            String.valueOf(result.isChargeStatus()),
                            String.valueOf(result.getAssistanceLevel()),
                            String.valueOf(result.getTorqueCrankNm()),
                            String.valueOf(result.getBikeWheelSpeedKmh()),
                            String.valueOf(result.getCadanceRpm()),
                            String.valueOf(result.getEngineRpm()),
                            String.valueOf(result.getEnginePowerWatt()),
                            String.valueOf(result.getWheelPowerWatt()),
                            String.valueOf(result.getRollTorque()),
                            String.valueOf(result.getLoadcellN()),
                            String.valueOf(result.getRolHz()),
                            String.valueOf(result.getHorizontalInclination()),
                            String.valueOf(result.getVerticalInclination()),
                            String.valueOf(result.getLoadPower()),
                            String.valueOf(result.isStatusPlug())
                    ));
                }

                writer.flush();
                return outputStream.toByteArray();
            } catch (IOException e) {
                throw new RuntimeException("Failed to generate CSV", e);
            }
        }
    }

}