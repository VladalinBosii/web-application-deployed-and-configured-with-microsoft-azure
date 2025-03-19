package be.kdg.integration4.evalebiketeam12.repository;


import be.kdg.integration4.evalebiketeam12.domain.Errors.SoftwareError;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SoftwareErrorRepository extends JpaRepository<SoftwareError, Long> {

    @Query("""
    SELECT se
    FROM SoftwareError se
    JOIN se.profile p
    JOIN Admin a ON a.id = p.id
    JOIN a.bikeShop bs
    WHERE a.email = :adminEmail
""")
    List<SoftwareError> findByAdminEmail(String adminEmail);



}

