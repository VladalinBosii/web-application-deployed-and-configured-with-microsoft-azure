package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.converters.CsvFileConverter;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.GeneralInfoDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportSummaryDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestMeasurementDto;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;

@Service
public class ReportServiceImpl implements ReportService {

    private ReportDto cachedReport;

    @Override
    public void parseAndCacheReport(MultipartFile file) throws Exception {
        try (InputStream is = file.getInputStream()) {
            Workbook workbook = WorkbookFactory.create(is);
            Sheet sheet = workbook.getSheetAt(0);

            // Parse general information and measurements from the Excel sheet.
            GeneralInfoDto generalInfo = parseGeneralInfo(sheet);
            List<TestMeasurementDto> measurements = parseTestMeasurements(sheet);

            cachedReport = new ReportDto(generalInfo, measurements);
            workbook.close();
        }
    }

    private GeneralInfoDto parseGeneralInfo(Sheet sheet) {
        Row row0 = sheet.getRow(1);
        String workshopName = row0 != null ? CsvFileConverter.getStringCellValue(row0.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)) : "";
        String technicianName = row0 != null ?
                CsvFileConverter.getStringCellValue(row0.getCell(5, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)) + " " +
                        CsvFileConverter.getStringCellValue(row0.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)) : "";
        String bikeBrand = row0 != null ? CsvFileConverter.getStringCellValue(row0.getCell(9, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)) : "";

        Row row1 = sheet.getRow(2);
        String workshopLocation = "";
        String bikeOwner = "";
        String bikeType = "";
        String mileage = "";
        String accuCapacity = "";
        String enginePowerNominal = "";
        if (row1 != null) {
            workshopLocation = CsvFileConverter.getStringCellValue(row1.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK))
                    + ", " + CsvFileConverter.getStringCellValue(row1.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            bikeOwner = CsvFileConverter.getStringCellValue(row1.getCell(5, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK))
                    + " " + CsvFileConverter.getStringCellValue(row1.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            bikeType = CsvFileConverter.getStringCellValue(row1.getCell(9, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            mileage = CsvFileConverter.getStringCellValue(row1.getCell(11, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            accuCapacity = CsvFileConverter.getStringCellValue(row1.getCell(13, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            enginePowerNominal = CsvFileConverter.getStringCellValue(row1.getCell(15, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
        }

        Row row2 = sheet.getRow(3);
        String testbenchNumber = "";
        String chassisNumber = "";
        String gearType = "";
        String maxSupport = "";
        String engineTorque = "";
        if (row2 != null) {
            testbenchNumber = CsvFileConverter.getStringCellValue(row2.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            chassisNumber = CsvFileConverter.getStringCellValue(row2.getCell(9, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            gearType = CsvFileConverter.getStringCellValue(row2.getCell(11, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            maxSupport = CsvFileConverter.getStringCellValue(row2.getCell(13, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            engineTorque = CsvFileConverter.getStringCellValue(row2.getCell(15, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
        }

        Row row3 = sheet.getRow(4);
        String reviewDate = "";
        String productionDate = "";
        String engineType = "";
        if (row3 != null) {
            reviewDate = CsvFileConverter.getStringCellValue(row3.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            productionDate = CsvFileConverter.getStringCellValue(row3.getCell(9, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
            engineType = CsvFileConverter.getStringCellValue(row3.getCell(11, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
        }

        return new GeneralInfoDto(workshopName, workshopLocation, technicianName, bikeBrand,
                bikeOwner, bikeType, mileage, accuCapacity, enginePowerNominal, testbenchNumber,
                chassisNumber, gearType, maxSupport, engineTorque, reviewDate, productionDate, engineType);
    }

    private List<TestMeasurementDto> parseTestMeasurements(Sheet sheet) {
        List<TestMeasurementDto> measurements = new ArrayList<>();
        for (int i = 7; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null || CsvFileConverter.isRowEmpty(row)) {
                break;
            }
            TestMeasurementDto tm = new TestMeasurementDto(
                    CsvFileConverter.parseDateTimeCell(row.getCell(0)),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(1)), 3),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(2)), 3),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(3)), 3),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(4)), 3),
                    CsvFileConverter.getBoolean(row.getCell(5)),
                    (int) CsvFileConverter.getDouble(row.getCell(6)),
                    CsvFileConverter.getDouble(row.getCell(7)),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(8)), 3),
                    (int) CsvFileConverter.getDouble(row.getCell(9)),
                    (int) CsvFileConverter.getDouble(row.getCell(10)),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(11)), 3),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(12)), 2),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(13)), 2),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(14)), 2),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(15)), 2),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(16)), 2),
                    CsvFileConverter.round(CsvFileConverter.getDouble(row.getCell(17)), 2),
                    (int) CsvFileConverter.getDouble(row.getCell(18)),
                    CsvFileConverter.getBoolean(row.getCell(19))
            );
            measurements.add(tm);
        }
        return measurements;
    }

    @Override
    public ReportDto getCachedReport() {
        return this.cachedReport;
    }

    @Override
    public ReportSummaryDto generateSummaryReport() {
        if (cachedReport == null) {
            throw new IllegalStateException("No cached report available.");
        }
        GeneralInfoDto generalInfo = cachedReport.generalInfo();
        List<TestMeasurementDto> measurements = cachedReport.measurements();

        double avgBatteryVoltage        = calculateAverage(measurements, TestMeasurementDto::batteryVoltage);
        double avgBatteryCurrent        = calculateAverage(measurements, TestMeasurementDto::batteryCurrent);
        double avgBatteryCapacity       = calculateAverage(measurements, TestMeasurementDto::batteryCapacity);
        double avgBatteryTemperature    = calculateAverage(measurements, TestMeasurementDto::batteryTemperature);
        double avgAssistanceLevel       = calculateAverage(measurements, tm -> tm.assistanceLevel());
        double avgTorqueCrank           = calculateAverage(measurements, TestMeasurementDto::torqueCrank);
        double avgBikeWheelSpeed        = calculateAverage(measurements, TestMeasurementDto::bikeWheelSpeed);
        double avgCadence               = calculateAverage(measurements, tm -> tm.cadence());
        double avgEngineRpm             = calculateAverage(measurements, tm -> tm.engineRpm());
        double avgEnginePower           = calculateAverage(measurements, TestMeasurementDto::enginePower);
        double avgWheelPower            = calculateAverage(measurements, TestMeasurementDto::wheelPower);
        double avgRolTorque             = calculateAverage(measurements, TestMeasurementDto::rolTorque);
        double avgLoadCell              = calculateAverage(measurements, TestMeasurementDto::loadCell);
        double avgRol                   = calculateAverage(measurements, TestMeasurementDto::rol);
        double avgHorizontalInclination = calculateAverage(measurements, TestMeasurementDto::horizontalInclination);
        double avgVerticalInclination   = calculateAverage(measurements, TestMeasurementDto::verticalInclination);
        double avgLoadPower             = calculateAverage(measurements, tm -> tm.loadPower());

        double batteryHealthScore = calculateBatteryHealthScore(measurements);
        String batteryHealthStatus = getBatteryHealthStatus(batteryHealthScore);


        double nominalEnginePower;
        try {
            nominalEnginePower = Double.parseDouble(generalInfo.enginePowerNominal());
        } catch (Exception e) {
            throw new IllegalStateException("Invalid engine power nominal value: " + generalInfo.enginePowerNominal());
        }
        double nominalTorque;
        try {
            nominalTorque = Double.parseDouble(generalInfo.engineTorque());
        } catch (Exception e) {
            throw new IllegalStateException("Invalid engine torque value: " + generalInfo.engineTorque());
        }
        double enginePowerScore = Math.min(avgEnginePower / nominalEnginePower, 1.0);
        double torqueScore = Math.min(avgTorqueCrank / nominalTorque, 1.0);
        double bikeHealthScore = (enginePowerScore * 0.5 + torqueScore * 0.5) * 100;

        return new ReportSummaryDto(
                generalInfo,
                avgBatteryVoltage,
                avgBatteryCurrent,
                avgBatteryCapacity,
                avgBatteryTemperature,
                avgAssistanceLevel,
                avgTorqueCrank,
                avgBikeWheelSpeed,
                avgCadence,
                avgEngineRpm,
                avgEnginePower,
                avgWheelPower,
                avgRolTorque,
                avgLoadCell,
                avgRol,
                avgHorizontalInclination,
                avgVerticalInclination,
                avgLoadPower,
                bikeHealthScore,
                batteryHealthScore,
                batteryHealthStatus,
                measurements
        );
    }


    private double calculateAverage(List<TestMeasurementDto> measurements, ToDoubleFunction<TestMeasurementDto> mapper) {
        return measurements.stream().mapToDouble(mapper).average().orElse(0);
    }

    private double calculateBatteryHealthScore(List<TestMeasurementDto> measurements) {
        double avgVoltage = calculateAverage(measurements, TestMeasurementDto::batteryVoltage);
        double avgCurrent = calculateAverage(measurements, TestMeasurementDto::batteryCurrent);
        double avgTemp = calculateAverage(measurements, TestMeasurementDto::batteryTemperature);


        double optimalVoltage = 48.0;
        double optimalTempMin = 20.0;
        double optimalTempMax = 35.0;
        double optimalCurrent = 10.0;

        double voltageScore = Math.min(avgVoltage / optimalVoltage, 1.0);
        double tempScore = (avgTemp >= optimalTempMin && avgTemp <= optimalTempMax) ? 1.0
                : (avgTemp < optimalTempMin ? avgTemp / optimalTempMin : optimalTempMax / avgTemp);
        double currentScore = avgCurrent <= optimalCurrent ? 1.0 : optimalCurrent / avgCurrent;

        return (voltageScore * 0.4 + tempScore * 0.3 + currentScore * 0.3) * 100;
    }

    private String getBatteryHealthStatus(double batteryHealthScore) {
        if (batteryHealthScore >= 80) {
            return "Good";
        } else if (batteryHealthScore >= 50) {
            return "Moderate";
        } else {
            return "Poor";
        }
    }
}
