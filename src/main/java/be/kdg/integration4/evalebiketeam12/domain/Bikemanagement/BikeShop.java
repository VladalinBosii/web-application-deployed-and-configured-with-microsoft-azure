package be.kdg.integration4.evalebiketeam12.domain.Bikemanagement;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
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
        private final List<TestBench> testBenches= new ArrayList<>();

        @OneToMany(mappedBy = "bikeShop", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
        private final List<Technician> technicians= new ArrayList<>();

        @OneToMany(mappedBy = "bikeShop", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
        private final List<Admin> admins= new ArrayList<>();

    public BikeShop() {}


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
