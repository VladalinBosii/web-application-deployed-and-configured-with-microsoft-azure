package be.kdg.integration4.evalebiketeam12.presentation.api.dto;

public record TestResultSummaryDto(
        double avgBatteryVoltage,
        double avgBatteryCurrent,
        double avgBatteryTemperature,
        double avgEnginePower,
        double bikeHealthScore,
        double batteryHealthScore,
        double avgBikeWheelSpeed,
        double avgWheelPower
) { }

