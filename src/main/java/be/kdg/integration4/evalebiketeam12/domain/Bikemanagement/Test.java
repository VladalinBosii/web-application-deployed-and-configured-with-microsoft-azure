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

    public Double maxEnginePower() {
        return results.stream()
                .mapToDouble(TestResult::getEnginePowerWatt)
                .max()
                .orElse(0.0);
    }

    public Double maxRollTorque(){
        return results.stream()
                .mapToDouble(TestResult::getRollTorque)
                .max()
                .orElse(0.0);
    }
    public Double maxSupport(){
        double maxPowerMeasured = results.stream()
                .mapToDouble(TestResult::getEnginePowerWatt)
                .max()
                .orElse(0.0);
        return bike.getBikeModel().getMaxSupport() - (bike.getBikeModel().getMaxSupport()/maxPowerMeasured);
    }

    public Double maxWheelPower(){
        return results.stream()
                .mapToDouble(TestResult::getWheelPowerWatt)
                .max()
                .orElse(0.0);
    }

    public int getScoreTestProcedures(){
        //engine power dev
        double enginePowerDeviation = Math.abs((maxEnginePower()-bike.getBikeModel().getEnginePowerMax())/bike.getBikeModel().getEnginePowerMax())*100;
        //roll Torque dev
        double rollTorqueDeviation = Math.abs((maxRollTorque()-bike.getBikeModel().getEngineTorque())/bike.getBikeModel().getEngineTorque())*100;
        //max support dev
        double maxSupportDeviation =  Math.abs((maxSupport()-bike.getBikeModel().getMaxSupport())/bike.getBikeModel().getMaxSupport())*100;
        //max wheel power dev
        //double maxWheelPowerDeviation =  Math.abs((maxWheelPower()-bike.getBikeModel().get)/bike.getBikeModel().getEngineTorque())*100;
        return 0;
    }

}

