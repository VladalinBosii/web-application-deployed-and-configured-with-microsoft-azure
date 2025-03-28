package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BikeOwnerRepository extends JpaRepository<BikeOwner,Long> {
    @Query("SELECT bo from BikeOwner bo " +
            "join Bike bi On bo.id=bi.owner.id " +
            "join Test t on t.bike.id=bi.id " +
            "join Technician te on te.id=t.technician.id " +
            "where te.email = :email")
    List<BikeOwner> findAllByTechnicianEmail(String email);

    @Query("Select bo from BikeOwner bo " +
            "join Bike bi on bo.id=bi.owner.id " +
            "join Test t on t.bike.id=bi.id " +
            "join TestBench tb on tb.id=t.testBench.id " +
            "join BikeShop bs on bs.id=tb.bikeShop.id " +
            "join Admin a on a.bikeShop.id=bs.id " +
            "where a.email = :email")
    List<BikeOwner> findAllByAdminEmail(String email);
}
