package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
public class TestBench {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;

        @ManyToOne
        @JoinColumn(name = "bikeshop_id", nullable = false)
        private BikeShop bikeshop;

        @OneToMany(mappedBy = "testBench", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
        private List<Test> tests;

        @Column(nullable = false)
        private boolean status;

        @Column(nullable = false)
        private boolean condition;

        @Column(nullable = false)
        private LocalDate productionDate;

        private LocalDate sellDate;

        @Column(nullable = false)
        private long version;

    public TestBench() {
    }

    // Constructor with all fields
    public TestBench(long id, BikeShop bikeshop, List<Test> tests, boolean status, boolean condition, LocalDate productionDate, LocalDate sellDate, long version) {
        this.id = id;
        this.bikeshop = bikeshop;
        this.tests = tests;
        this.status = status;
        this.condition = condition;
        this.productionDate = productionDate;
        this.sellDate = sellDate;
        this.version = version;
    }

    @Override
    public String toString() {
        return "TestBench{" +
                "id=" + id +
                ", bikeshop=" + bikeshop +
                ", tests=" + tests +
                ", status=" + status +
                ", condition=" + condition +
                ", productionDate=" + productionDate +
                ", sellDate=" + sellDate +
                ", version=" + version +
                '}';
    }
}
