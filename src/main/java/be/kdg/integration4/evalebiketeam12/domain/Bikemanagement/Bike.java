package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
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
    private final List<Test> tests= new ArrayList<>();

    @ManyToOne
    private BikeOwner owner;

    public Bike() {}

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
