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
public class Bike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String chassisNumber;
    private LocalDate productionDate;
    private double mileage;
    private double accuCapacity;

    @ManyToOne(fetch = FetchType.LAZY)
    private BikeModel bikeModel;

    @OneToMany(mappedBy = "bike", fetch = FetchType.LAZY)
    private final List<Test> tests= new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private BikeOwner owner;

    public Bike() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getChassisNumber() {
        return chassisNumber;
    }

    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }

    public LocalDate getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(LocalDate productionDate) {
        this.productionDate = productionDate;
    }

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    public double getAccuCapacity() {
        return accuCapacity;
    }

    public void setAccuCapacity(double accuCapacity) {
        this.accuCapacity = accuCapacity;
    }

    public BikeModel getBikeModel() {
        return bikeModel;
    }

    public void setBikeModel(BikeModel bikeModel) {
        this.bikeModel = bikeModel;
    }

    public List<Test> getTests() {
        return tests;
    }

    public BikeOwner getOwner() {
        return owner;
    }

    public void setOwner(BikeOwner owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "Bike{" +
                "id=" + id +
                ", chassisNumber='" + chassisNumber + '\'' +
                ", productionDate=" + productionDate +
                ", mileage=" + mileage +
                ", accuCapacity=" + accuCapacity +
                ", bikeModel=" + bikeModel +
                ", tests=" + tests +
                ", owner=" + owner +
                '}';
    }
}
