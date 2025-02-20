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

    @ManyToOne()
    private Bike bike;

    @ManyToOne()
    private TestBench testBench;

    @ManyToOne()
    private Technician technician;

    public Test() {

    }

    public Test(LocalDateTime dateTime, double batteryVoltage, double batteryCurrent, double batteryCapacity, boolean chargeStatus, double batteryTemperature, int assistanceLevel, double torqueCrank, double bikeWheelSpeed, int cadance, int engine, double enginePower, double wheelPower, double rolTorque, double loadCell, double rol, double horizontalInclinationSensor, double verticalInclinationSensor, int loadPower, boolean statusPlug, Bike bike, TestBench testBench, Technician technician) {
        this.dateTime = dateTime;
        this.batteryVoltage = batteryVoltage;
        this.batteryCurrent = batteryCurrent;
        this.batteryCapacity = batteryCapacity;
        this.chargeStatus = chargeStatus;
        this.batteryTemperature = batteryTemperature;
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
