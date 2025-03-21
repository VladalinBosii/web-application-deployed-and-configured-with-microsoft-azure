package be.kdg.integration4.evalebiketeam12.presentation.api.dto;
import java.util.List;

public record ReportSummaryDto(
        double avgBatteryVoltage,
        double avgBatteryCurrent,
        double avgBatteryTemperature,
        double avgEnginePower,
        double bikeHealthScore,
        double batteryHealthScore,
        double avgBikeWheelSpeed,
        double avgWheelPower,
        List<TestMeasurementDto> measurements
) { }

