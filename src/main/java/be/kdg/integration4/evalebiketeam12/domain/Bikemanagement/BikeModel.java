package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class BikeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Size bikeSize;

    @Column(nullable = false)
    private String gearType;

    @Column(nullable = false)
    private String engineType;

    @Enumerated(EnumType.STRING)
    private Powertrain powertrain;

    @Column(nullable = false)
    private double maxSupport;

    @Column(nullable = false)
    private double enginePowerMax;

    @Column(nullable = false)
    private double enginePowerNominal;

    @Column(nullable = false)
    private double engineTorque;

    @OneToMany(mappedBy="bikeModel",fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private List<Bike> bikes;

}
