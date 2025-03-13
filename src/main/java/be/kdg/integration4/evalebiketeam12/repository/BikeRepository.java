package be.kdg.integration4.evalebiketeam12.repository;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BikeRepository extends JpaRepository<Bike,Long> {

    @Query("""
            select bike
            from Bike bike
                        left join fetch bike.bikeModel
                        left join fetch bike.owner""")
    List<Bike> findAll();
    @Query("""
            select bike
            from Bike bike
                        left join fetch bike.bikeModel
                        left join fetch bike.owner
            where bike.id = :id""")
    Optional<Bike> findById(long id);
    @Query("""
            select bike
            from Bike bike
                        left join fetch bike.bikeModel
                        left join fetch bike.owner
            where bike.owner = :id""")
    Optional<Bike> findBikesByOwnerId(long id);

    @Query("""
            select bike
            from Bike bike
                        left join fetch bike.bikeModel
                        left join fetch bike.owner
            where bike.owner.email = :email""")
    List<Bike> findBikesByOwnerEmail(String email);
    @Query("""
            select bike
            from Bike bike
                        left join fetch bike.bikeModel
                        left join fetch bike.owner
            where bike.owner.email = :email and bike.id = :id""")
    Optional<Bike> findBikeByIdOfOwner(long id,String email);

   // @Query("""
   //         select bike
   //         from Bike bike
   //                     left join fetch bike.bikeModel
   //                     left join fetch bike.owner
   //                     left join fetch bike.tests
   //                     left join fetch
   //         where """)
   // List<Bike> findBikesByBikeShopEmployeeEmail(String email);
}
