package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
public class Bike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String brand;
    private String type;
    private String chassisNumber;
    private LocalDate productionDate;

    @Enumerated(EnumType.STRING)
    private Size bikeSize;
    private double mileage;
    private String gearType;
    private String engineType;

    @Enumerated(EnumType.STRING)
    private Powertrain powertrain;
    private double accuCapacity;
    private double maxSupport;
    private double enginePowerMax;
    private double enginePowerNominal;
    private double engineTorque;

    @OneToMany
    private List<Test> tests;

    @ManyToOne
    private BikeOwner owner;

    // Default Constructor
    public Bike() {}

    // Parameterized Constructor
    public Bike(String brand, String type, String chassisNumber, LocalDate productionDate, Size bikeSize,
                double mileage, String gearType, String engineType, Powertrain powertrain,
                double accuCapacity, double maxSupport, double enginePowerMax, double enginePowerNominal,
                double engineTorque, List<Test> tests, BikeOwner owner) {
        this.brand = brand;
        this.type = type;
        this.chassisNumber = chassisNumber;
        this.productionDate = productionDate;
        this.bikeSize = bikeSize;
        this.mileage = mileage;
        this.gearType = gearType;
        this.engineType = engineType;
        this.powertrain = powertrain;
        this.accuCapacity = accuCapacity;
        this.maxSupport = maxSupport;
        this.enginePowerMax = enginePowerMax;
        this.enginePowerNominal = enginePowerNominal;
        this.engineTorque = engineTorque;
        this.tests = tests;
        this.owner = owner;
    }



    // ToString Method
    @Override
    public String toString() {
        return "Bike{" +
                "brand='" + brand + '\'' +
                ", type='" + type + '\'' +
                ", chassisNumber='" + chassisNumber + '\'' +
                ", productionDate=" + productionDate +
                ", bikeSize=" + bikeSize +
                ", mileage=" + mileage +
                ", gearType='" + gearType + '\'' +
                ", engineType='" + engineType + '\'' +
                ", powertrain=" + powertrain +
                ", accuCapacity=" + accuCapacity +
                ", maxSupport=" + maxSupport +
                ", enginePowerMax=" + enginePowerMax +
                ", enginePowerNominal=" + enginePowerNominal +
                ", engineTorque=" + engineTorque +
                ", tests=" + tests +
                ", owner=" + owner +
                '}';
    }
}
