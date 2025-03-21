package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class TestBench {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(nullable = false)
        private BikeShop bikeShop;

        @OneToMany(mappedBy = "testBench", fetch = FetchType.LAZY)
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


    @Override
    public String toString() {
        return "TestBench{" +
                "id=" + id +
                ", bikeshop=" + bikeShop +
                ", tests=" + tests +
                ", status=" + status +
                ", condition=" + condition +
                ", productionDate=" + productionDate +
                ", sellDate=" + sellDate +
                ", version=" + version +
                '}';
    }
}
