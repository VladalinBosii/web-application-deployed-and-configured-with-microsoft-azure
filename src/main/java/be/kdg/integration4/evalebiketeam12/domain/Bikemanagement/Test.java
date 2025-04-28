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
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "test")
    private final List<TestBenchError> errors = new ArrayList<>();
    @ManyToOne(fetch = FetchType.LAZY)
    private Bike bike;
    @ManyToOne(fetch = FetchType.LAZY)
    private TestBench testBench;
    @ManyToOne(fetch = FetchType.LAZY)
    private Technician technician;
    @Embedded
    private BikeCondition bikeCondition;

}

