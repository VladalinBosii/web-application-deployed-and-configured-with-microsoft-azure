package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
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

        @OneToMany(mappedBy = "bikeShop", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<TestBench> testBenches;

        @OneToMany(mappedBy = "bikeShop", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<Technician> technicians;

        @OneToMany(mappedBy = "bikeShop", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<Admin> admins;

    public BikeShop() {}

    public BikeShop(String name, String city, String country, List<TestBench> testBenches,
                    List<Technician> technicians, List<Admin> admins) {
        this.name = name;
        this.city = city;
        this.country = country;
        this.testBenches = testBenches;
        this.technicians = technicians;
        this.admins = admins;
    }
    @Override
    public String toString() {
        return "BikeShop{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", testBenches=" + testBenches +
                ", technicians=" + technicians +
                ", admins=" + admins +
                '}';
    }

}
