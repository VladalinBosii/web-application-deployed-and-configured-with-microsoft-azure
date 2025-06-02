package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import be.kdg.integration4.evalebiketeam12.repository.BikeShopRepository;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import be.kdg.integration4.evalebiketeam12.repository.TechnicianRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Optional;

@Service
public class TechnicianServiceImpl implements TechnicianService {

    private final TechnicianRepository technicianRepository;
    private final BikeShopRepository bikeShopRepository;
    private final ProfileRepository profileRepository;

    public TechnicianServiceImpl(TechnicianRepository technicianRepository, BikeShopRepository bikeShopRepository, ProfileRepository profileRepository) {
        this.technicianRepository = technicianRepository;
        this.bikeShopRepository = bikeShopRepository;
        this.profileRepository = profileRepository;
    }

    @Override
    public Optional<Technician> getTechnicianById(long id) {
        return technicianRepository.findById(id);
    }

    @Override
    public List<Technician> getTechniciansbyAuthenticationWithBikeShop() {
        return switch (SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()) {
            case "ROLE_SUPERADMIN" -> technicianRepository.findAllWithBikeShop();
            case "ROLE_ADMIN" ->  technicianRepository.findAllByAdminEmailWithBikeShop(SecurityContextHolder.getContext().getAuthentication().getName());
            default -> throw new IllegalStateException("Unexpected role: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority());
        };
    }

    @Override
    public void deleteTechnician(long id) {
        technicianRepository.deleteById(id);
    }

    @Override
    @Transactional
    public boolean changeTechnician(long technicianId, String email, String firstName, String lastName, long bikeShopId) {
        var technicianOptional = technicianRepository.findById(technicianId);
        if (technicianOptional.isEmpty()) {
            return false;
        }
        var technician = technicianOptional.get();
        technician.setEmail(email);
        technician.setFirstName(firstName);
        technician.setLastName(lastName);
        technician.addBikeShop(bikeShopRepository.findById(bikeShopId).isEmpty() ? null : bikeShopRepository.findById(bikeShopId).get());
        technicianRepository.save(technician);

        return true;
    }

    @Override
    public boolean isAuthorized(long id) {
        return technicianRepository.existsByIdAndEmployeeEmail(id, SecurityContextHolder.getContext().getAuthentication().getName());
    }
    public Long getIdByEmail(String email) {
        return profileRepository.findIdByEmail(email);
    }

    @Override
    public List<Technician> searchTechniciansByBikeShopName(String bikeShopName) {
        return technicianRepository.findTechnicianByBikeShops(bikeShopName);
    }
}
