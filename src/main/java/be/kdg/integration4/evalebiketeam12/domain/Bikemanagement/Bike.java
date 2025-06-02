package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
public class Bike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false,unique = true)
    private String chassisNumber;
    @Column(nullable = false)
    private LocalDate productionDate;
    @Column(nullable = false)
    private double mileage;
    @Column(nullable = false)
    private double accuCapacity;

    @ManyToOne(fetch = FetchType.LAZY)
    private BikeModel bikeModel;

    @OneToMany(mappedBy = "bike", fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private final List<Test> tests= new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private BikeOwner owner;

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
