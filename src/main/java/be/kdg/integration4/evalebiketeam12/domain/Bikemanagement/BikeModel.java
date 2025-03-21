package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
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

}
