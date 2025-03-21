package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Errors.TestBenchError;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Test {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dateTime;
    private double batteryVoltage;
    private double batteryCurrent;
    private double batteryCapacity;
    private double batteryTemperature;
    private boolean chargeStatus;
    private int assistanceLevel;
    private double torqueCrank;
    private double bikeWheelSpeed;
    private int cadance;
    private int engine;
    private double enginePower;
    private double wheelPower;
    private double rolTorque;
    private double loadCell;
    private double rol;
    private double horizontalInclinationSensor;
    private double verticalInclinationSensor;
    private int loadPower;
    private boolean statusPlug;
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "test")
    private final List<TestBenchError> errors = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private Bike bike;

    @ManyToOne(fetch = FetchType.LAZY)
    private TestBench testBench;

    @ManyToOne(fetch = FetchType.LAZY)
    private Technician technician;

    @Override
    public String toString() {
        return "Test{" +
                "id=" + id +
                ", dateTime=" + dateTime +
                ", batteryVoltage=" + batteryVoltage +
                ", batteryCurrent=" + batteryCurrent +
                ", batteryCapacity=" + batteryCapacity +
                ", batteryTemperature=" + batteryTemperature +
                ", chargeStatus=" + chargeStatus +
                ", assistanceLevel=" + assistanceLevel +
                ", torqueCrank=" + torqueCrank +
                ", bikeWheelSpeed=" + bikeWheelSpeed +
                ", cadance=" + cadance +
                ", engine=" + engine +
                ", enginePower=" + enginePower +
                ", wheelPower=" + wheelPower +
                ", rolTorque=" + rolTorque +
                ", loadCell=" + loadCell +
                ", rol=" + rol +
                ", horizontalInclinationSensor=" + horizontalInclinationSensor +
                ", verticalInclinationSensor=" + verticalInclinationSensor +
                ", loadPower=" + loadPower +
                ", statusPlug=" + statusPlug +
                ", bike=" + bike +
                ", testBench=" + testBench +
                ", technician=" + technician +
                '}';
    }
}
