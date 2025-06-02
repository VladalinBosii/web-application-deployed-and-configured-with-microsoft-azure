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
            "JOIN bo.bikeShops bs " +
            "JOIN bs.profiles e ON TYPE(e) = Admin or TYPE(e) = Technician "+
            "WHERE e.email = :email ")
    List<Bike> findBikesByEmployeeEmailWithBikeModelAndOwner(String email);

    @Query("SELECT COUNT(b) > 0 FROM Bike b " +
            "JOIN b.owner bo " +
            "JOIN bo.bikeShops bs " +
            "JOIN bs.profiles e ON TYPE(e) = Admin or TYPE(e) = Technician " +
            "WHERE b.id = :bikeId AND e.email = :email")
    boolean existsByIdAndEmployeeEmail(@Param("bikeId") long bikeId, String email);

//    @Query("""
//        select b
//          from Test t
//          join t.bike b
//          left join fetch b.bikeModel
//          left join fetch b.owner
//         where t.testId = :testId
//        """)
//    Optional<Bike> findByTestIdWithBikeModelAndOwner(String testId);

    @Query("SELECT b FROM Bike b " +
            "JOIN FETCH b.bikeModel bm " +
            "WHERE bm.brand = :brand AND bm.type = :type")
    List<Bike> findBikeByBikeModelBrandAndType(@Param("brand") String brand, @Param("type") String type);

}
