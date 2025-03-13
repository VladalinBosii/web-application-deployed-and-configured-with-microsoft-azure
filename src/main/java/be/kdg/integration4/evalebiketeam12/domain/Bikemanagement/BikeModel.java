package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Entity
public class BikeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String brand;
    private String type;

    @Enumerated(EnumType.STRING)
    private Size bikeSize;
    private String gearType;
    private String engineType;
    @Enumerated(EnumType.STRING)
    private Powertrain powertrain;
    private double maxSupport;
    private double enginePowerMax;
    private double enginePowerNominal;
    private double engineTorque;

    @OneToMany(mappedBy="bikeModel",fetch = FetchType.LAZY)
    private List<Bike> bikes;

    public BikeModel() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Size getBikeSize() {
        return bikeSize;
    }

    public void setBikeSize(Size bikeSize) {
        this.bikeSize = bikeSize;
    }

    public String getGearType() {
        return gearType;
    }

    public void setGearType(String gearType) {
        this.gearType = gearType;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public Powertrain getPowertrain() {
        return powertrain;
    }

    public void setPowertrain(Powertrain powertrain) {
        this.powertrain = powertrain;
    }

    public double getMaxSupport() {
        return maxSupport;
    }

    public void setMaxSupport(double maxSupport) {
        this.maxSupport = maxSupport;
    }

    public double getEnginePowerMax() {
        return enginePowerMax;
    }

    public void setEnginePowerMax(double enginePowerMax) {
        this.enginePowerMax = enginePowerMax;
    }

    public double getEnginePowerNominal() {
        return enginePowerNominal;
    }

    public void setEnginePowerNominal(double enginePowerNominal) {
        this.enginePowerNominal = enginePowerNominal;
    }

    public double getEngineTorque() {
        return engineTorque;
    }

    public void setEngineTorque(double engineTorque) {
        this.engineTorque = engineTorque;
    }

    public List<Bike> getBikes() {
        return bikes;
    }

    public void setBikes(List<Bike> bikes) {
        this.bikes = bikes;
    }

    public BikeModel(double engineTorque, double enginePowerNominal, double enginePowerMax, double maxSupport, Powertrain powertrain, String engineType, String gearType, Size bikeSize, String type, String brand) {
        this.engineTorque = engineTorque;
        this.enginePowerNominal = enginePowerNominal;
        this.enginePowerMax = enginePowerMax;
        this.maxSupport = maxSupport;
        this.powertrain = powertrain;
        this.engineType = engineType;
        this.gearType = gearType;
        this.bikeSize = bikeSize;
        this.type = type;
        this.brand = brand;
    }
}
