package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

import java.util.List;

public record ReportSummaryDto(
        GeneralInfoDto generalInfo,
        double avgBatteryVoltage,
        double avgBatteryCurrent,
        double avgBatteryCapacity,
        double avgBatteryTemperature,
        double avgAssistanceLevel,
        double avgTorqueCrank,
        double avgBikeWheelSpeed,
        double avgCadence,
        double avgEngineRpm,
        double avgEnginePower,
        double avgWheelPower,
        double avgRolTorque,
        double avgLoadCell,
        double avgRol,
        double avgHorizontalInclination,
        double avgVerticalInclination,
        double avgLoadPower,
        double bikeHealthScore,
        double batteryHealthScore,
        String batteryHealthStatus,
        List<TestMeasurementDto> measurements
) { }
