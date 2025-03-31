package be.kdg.integration4.evalebiketeam12.domain.Profiles;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.domain.Errors.TestBenchError;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "profile_type", discriminatorType = DiscriminatorType.STRING)
@NoArgsConstructor(force = true)
@Data
public abstract class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;

    @OneToMany(fetch=FetchType.LAZY, mappedBy = "profile")
    private final List<Log> logs = new ArrayList<>();

    @ManyToMany(fetch= FetchType.LAZY, mappedBy = "profiles")
    private final List<BikeShop> bikeShops = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "profile")
    private final ProfileRequest profileRequest;

    public void addBikeShop(BikeShop bikeShop) {
        if(bikeShops.size() == 1) {
            bikeShops.getFirst().getProfiles().remove(this);
            bikeShops.removeFirst();
        }
        bikeShops.add(bikeShop);
        bikeShop.getProfiles().add(this);
    }
}
