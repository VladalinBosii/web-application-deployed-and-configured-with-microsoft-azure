package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
public class TestResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime timestamp;
    private double batteryVoltage;
    private double batteryCurrent;
    private double batteryCapacity;
    private double batteryTemperatureCelsius;
    private boolean chargeStatus;
    private int assistanceLevel;
    private double torqueCrankNm;
    private double bikeWheelSpeedKmh;
    private int cadanceRpm;
    private int engineRpm;
    private double enginePowerWatt;
    private double wheelPowerWatt;
    private double rollTorque;
    @Column(name = "loadcell_n")
    private double loadcellN;
    private double rolHz;
    private double horizontalInclination;
    private double verticalInclination;
    private int loadPower;
    private boolean statusPlug;

    @ManyToOne(optional = false)
    @JoinColumn(name = "test_id")
    private Test test;
}
