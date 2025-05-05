package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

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
    private String testId;
    private LocalDateTime savedAt;
    @OneToMany(mappedBy = "test", cascade = CascadeType.REMOVE, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TestResult> results = new ArrayList<>();
    @ManyToOne(fetch = FetchType.LAZY)
    private Bike bike;
    @ManyToOne(fetch = FetchType.LAZY)
    private TestBench testBench;
    @ManyToOne(fetch = FetchType.LAZY)
    private Technician technician;
    @Embedded
    private BikeCondition bikeCondition;

    public Double getEnginePowerMaxMeasured() {
        return results.stream()
                .mapToDouble(TestResult::getEnginePowerWatt)
                .max()
                .orElse(0.0);
    }

    public Double getEnginePowerMaxPercentage() {
        return (Math.abs(getEnginePowerMaxMeasured()-bike.getBikeModel().getEnginePowerMax())/bike.getBikeModel().getEnginePowerMax())*100;
    }

    public Double getEngineTorqueMaxMeasured() {
        return results.stream()
                .mapToDouble(TestResult::getRollTorque)
                .max()
                .orElse(0.0);
    }

    public Double getEngineTorqueMaxPercentage() {

        return Math.abs((getEngineTorqueMaxMeasured()-bike.getBikeModel().getEngineTorque())/bike.getBikeModel().getEngineTorque())*100;
    }

    public Double getMaxSupportMeasured() {
        double maxPowerMeasured = results.stream()
                .mapToDouble(TestResult::getEnginePowerWatt)
                .max()
                .orElse(0.0);
        return bike.getBikeModel().getMaxSupport() - (bike.getBikeModel().getMaxSupport()/maxPowerMeasured);
    }

    public Double getMaxSupportPercentage() {

        return Math.abs((getMaxSupportMeasured()-bike.getBikeModel().getMaxSupport())/bike.getBikeModel().getMaxSupport())*100;
    }

    public Double getMaxWheelPowerMeasured(){
        return results.stream()
                .mapToDouble(TestResult::getWheelPowerWatt)
                .max()
                .orElse(0.0);
    }

    public Double getMaxWheelPowerPercentage() {

        return 0.0;
       // return Math.abs((getMaxWheelPower()-bike.getBikeModel().get)/bike.getBikeModel().getEngineTorque())*100;
    }

    public int getScoreTestProcedures(){
        return (int) Math.round(100-((getEnginePowerMaxPercentage()+getEngineTorqueMaxPercentage()+getMaxSupportPercentage()+getMaxWheelPowerPercentage())/4));
    }

    public Double getContinuousLoad(){

        return results.stream()
                .mapToDouble(TestResult::getEnginePowerWatt)
                .max()
                .orElse(0.0);
    }

    public Double getTemperatureRise(){
        Double maxT=results.stream().mapToDouble(TestResult::getBatteryTemperatureCelsius).max().orElse(0.0);
        Double minT=results.stream().mapToDouble(TestResult::getBatteryTemperatureCelsius).min().orElse(0.0);
        return maxT-minT;
    }

    public int getLoadScore(){
        return 0;
    }

    public Double getAvailableCapacity(){
        return 0.0;
    }

    public Double getBatteryHealth(){
        return 0.0;
    }

    public int getBatteryScore(){
        return 0;
    }

    public String getAxles(){
        return "";
    }

    public String getTrapsas(){
        return "";
    }

    public int getBearingsHealthScore(){
        return 0;
    }

}

