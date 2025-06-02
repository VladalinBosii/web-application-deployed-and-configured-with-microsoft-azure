package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class BikeShop {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String name;

        @Column(nullable = false)
        private String city;

        @Column(nullable = false)
        private String country;

        @OneToMany(mappedBy = "bikeShop", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
        @OnDelete(action = OnDeleteAction.SET_NULL)
        private final List<TestBench> testBenches= new ArrayList<>();

        @ManyToMany(fetch = FetchType.LAZY)
        @JoinTable(
                name = "profile_bike_shop",
                joinColumns = @JoinColumn(name = "bike_shop_id"),
                inverseJoinColumns = @JoinColumn(name = "profile_id")
        )
        private final List<Profile> profiles = new ArrayList<>();

    @Override
    public String toString() {
        return "BikeShop{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", testBenches=" + testBenches;
    }

}
