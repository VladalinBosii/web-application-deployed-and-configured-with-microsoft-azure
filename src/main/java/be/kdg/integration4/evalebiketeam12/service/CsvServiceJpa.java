package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestResult;
import be.kdg.integration4.evalebiketeam12.repository.TestResultRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CsvServiceJpa implements CsvService {
    private static final String CSV_HEADER = "timestamp,batteryVoltage,batteryCurrent,batteryCapacity,batteryTemperatureCelsius,chargeStatus,assistanceLevel,torqueCrankNm,bikeWheelSpeedKmh,cadanceRpm,engineRpm,enginePowerWatt,wheelPowerWatt,rollTorque,loadcellN,rolHz,horizontalInclination,verticalInclination,loadPower,statusPlug";
    private final TestResultRepository testResultRepository;

    public CsvServiceJpa(TestResultRepository testResultRepository) {
        this.testResultRepository = testResultRepository;
    }

    @Override
    public byte[] getCsvFromTestId(String testId) {
        List<TestResult> results = testResultRepository.findByTestId(testId);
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
    @Override
    public Optional<Test> getTestFromCsv(MultipartFile file) throws Exception {
        List<TestResult> results = new ArrayList<>();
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
                if (values.length < 20) {  // Adjusted to check for 20 elements (index 0-19)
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

                    results.add(ts);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            Test test = new Test();
            test.setResults(results);
            return Optional.of(test);
        }
    }
}