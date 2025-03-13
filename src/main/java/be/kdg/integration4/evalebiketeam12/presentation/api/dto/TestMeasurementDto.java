package be.kdg.integration4.evalebiketeam12.presentation.api.dto;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public record TestMeasurementDto(
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss.SSS")
        LocalDateTime dateTime,
        double batteryVoltage,
        double batteryCurrent,
        double batteryCapacity,
        double batteryTemperature,
        boolean chargeStatus,
        int assistanceLevel,
        double torqueCrank,
        double bikeWheelSpeed,
        int cadence,
        int engineRpm,
        double enginePower,
        double wheelPower,
        double rolTorque,
        double loadCell,
        double rol,
        double horizontalInclination,
        double verticalInclination,
        int loadPower,
        boolean statusPlug
) { }

