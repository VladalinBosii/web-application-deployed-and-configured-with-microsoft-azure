package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Test {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dateTime;
    private Double batteryVoltage;
    private Double batteryCurrent;
    private Double batteryCapacity;
    private Double batteryTemperature;
    private boolean chargeStatus;
    private int assistanceLevel;
    private Double torqueCrank;
    private Double bikeWheelSpeed;
    private int cadance;
    private int engine;
    private Double enginePower;
    private Double wheelPower;
    private Double rolTorque;
    private Double loadCell;
    private Double rol;
    private Double horizontalInclinationSensor;
    private Double verticalInclinationSensor;
    private int loadPower;
    private boolean statusPlug;

    @ManyToOne()
    private Bike bike;

    @ManyToOne()
    private TestBench testBench;

    @ManyToOne()
    private Technician technician;

    public Test() {

    }

    public Test(LocalDateTime dateTime, Double batteryVoltage, Double batteryCurrent, Double batteryCapacity, Double batteryTemperature, boolean chargeStatus, int assistanceLevel, Double torqueCrank, Double bikeWheelSpeed, int cadance, int engine, Double enginePower, Double wheelPower, Double rolTorque, Double loadCell, Double rol, Double horizontalInclinationSensor, Double verticalInclinationSensor, int loadPower, boolean statusPlug, Bike bike, TestBench testBench, Technician technician) {
        this.dateTime = dateTime;
        this.batteryVoltage = batteryVoltage;
        this.batteryCurrent = batteryCurrent;
        this.batteryCapacity = batteryCapacity;
        this.batteryTemperature = batteryTemperature;
        this.chargeStatus = chargeStatus;
        this.assistanceLevel = assistanceLevel;
        this.torqueCrank = torqueCrank;
        this.bikeWheelSpeed = bikeWheelSpeed;
        this.cadance = cadance;
        this.engine = engine;
        this.enginePower = enginePower;
        this.wheelPower = wheelPower;
        this.rolTorque = rolTorque;
        this.loadCell = loadCell;
        this.rol = rol;
        this.horizontalInclinationSensor = horizontalInclinationSensor;
        this.verticalInclinationSensor = verticalInclinationSensor;
        this.loadPower = loadPower;
        this.statusPlug = statusPlug;
        this.bike = bike;
        this.testBench = testBench;
        this.technician = technician;
    }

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
