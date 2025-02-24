package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class TestBench {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;

        @ManyToOne
        @JoinColumn(name = "bikeshop_id", nullable = false)
        private BikeShop bikeshop;

        @OneToMany(mappedBy = "testBench", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
        private final List<Test> tests= new ArrayList<>();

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
