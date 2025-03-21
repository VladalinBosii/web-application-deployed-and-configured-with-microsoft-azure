package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BikeRepository extends JpaRepository<Bike,Long> {

    @Query("""
            select bike
            from Bike bike
                        left join fetch bike.bikeModel
                        left join fetch bike.owner
            where bike.id = :id""")
    Optional<Bike> findByIdWithBikeModelAndOwner(long id);

    @Query("""
            select bike
            from Bike bike
                        left join fetch bike.bikeModel
            where bike.id = :id""")
    Optional<Bike> findByIdWithBikeModel(long id);

    @Query("""
        select bike
            from Bike bike
                        left join fetch bike.bikeModel
                        left join fetch bike.owner""")
    List<Bike> findAllWithBikeModelAndOwner();

    @Query("""
            select bike
            from Bike bike
                        left join fetch bike.bikeModel
                        left join fetch bike.owner
            where bike.owner.email = :email""")
    List<Bike> findBikesByOwnerEmailWithBikeModelAndOwner(String email);

    @Query("SELECT b FROM Bike b " +
            "JOIN fetch b.owner bo " +
            "JOIN fetch b.bikeModel bm " +
            "JOIN Test t ON b.id = t.bike.id " +
            "JOIN t.testBench tb " +
            "JOIN tb.bikeShop bs " +
            "JOIN Admin a ON bs.id = a.bikeShop.id " +
            "WHERE a.email = :email")
    List<Bike> findBikesByAdminEmailWithBikeModelAndOwner(String email);

    @Query("SELECT b FROM Bike b " +
            "JOIN fetch b.owner bo " +
            "JOIN fetch b.bikeModel bm " +
            "JOIN Test t ON b.id = t.bike.id " +
            "JOIN Technician tech ON t.technician.id = tech.id " +
            "WHERE tech.email = :email")
    List<Bike> findBikesByTechnicianEmailWithBikeModelAndOwner(@Param("email") String email);

    @Query("SELECT COUNT(b) > 0 FROM Bike b " +
            "JOIN b.tests t " +
            "JOIN t.testBench tb " +
            "JOIN tb.bikeShop bs " +
            "JOIN bs.admins a " +
            "WHERE b.id = :bikeId AND a.email = :adminEmail")
    boolean existsByIdAndAdminEmail(@Param("bikeId") long bikeId, @Param("adminEmail") String adminEmail);

    @Query("SELECT COUNT(b) > 0 FROM Bike b " +
            "JOIN b.tests t " +
            "JOIN t.technician tech " +
            "WHERE b.id = :bikeId AND tech.email = :technicianEmail")
    boolean existsByIdAndTechnicianEmail(@Param("bikeId") long bikeId, @Param("technicianEmail") String technicianEmail);
}
