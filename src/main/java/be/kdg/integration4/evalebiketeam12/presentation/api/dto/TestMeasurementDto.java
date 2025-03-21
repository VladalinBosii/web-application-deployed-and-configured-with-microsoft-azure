package be.kdg.integration4.evalebiketeam12.presentation.api.dto;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public record TestMeasurementDto(
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss.SSS")
        LocalDateTime dateTime,
        double batteryVoltage,
        double batteryCurrent,
        double batteryCapacity,
        double batteryTemperatureCelsius,
        boolean chargeStatus,
        int assistanceLevel,
        double torqueCrankNm,
        double bikeWheelSpeedKmh,
        int cadanceRpm,
        int engineRpm,
        double enginePowerWatt,
        double wheelPowerWatt,
        double rollTorque,
        double loadcellN,
        double rolHz,
        double horizontalInclination,
        double verticalInclination,
        int loadPower,
        boolean statusPlug
) { }




