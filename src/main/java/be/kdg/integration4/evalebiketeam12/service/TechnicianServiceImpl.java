package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.TechnicianMapper;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import be.kdg.integration4.evalebiketeam12.repository.TechnicianRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TechnicianServiceImpl implements TechnicianService {

    private final TechnicianRepository technicianRepository;
    private final TechnicianMapper technicianMapper;
    private final ProfileRepository profileRepository;

    public TechnicianServiceImpl(TechnicianRepository technicianRepository, TechnicianMapper technicianMapper, ProfileRepository profileRepository) {
        this.technicianRepository = technicianRepository;
        this.technicianMapper = technicianMapper;
        this.profileRepository = profileRepository;
    }

    @Override
    public List<TechnicianDTO> getAllTechniciansForAdmin(String email) {
        Profile adminProfile = profileRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!(adminProfile instanceof Admin admin)) {
            throw new RuntimeException("User is not an admin");
        }
        BikeShop bikeShop = admin.getBikeShop();
        // Fetch technicians associated with this BikeShop
        List<Technician> technicians = technicianRepository.findByBikeShop(bikeShop);
        return technicians.stream()
                .map(technicianMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteTechnicians(long technicianId) {
        Technician technicianProfile = technicianRepository.findById(technicianId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Technician not found"));
        technicianRepository.delete(technicianProfile);
    }
}
