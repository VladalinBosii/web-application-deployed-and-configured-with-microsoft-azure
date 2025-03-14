package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Admin;
import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateTechnicianDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.TechnicianMapper;
import be.kdg.integration4.evalebiketeam12.repository.ProfileRepository;
import be.kdg.integration4.evalebiketeam12.repository.TechnicianRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TechnicianServiceImpl implements TechnicianService {

    private final TechnicianRepository technicianRepository;
    private final ProfileRepository profileRepository;
    private final TechnicianMapper technicianMapper;

    public TechnicianServiceImpl(TechnicianRepository technicianRepository, ProfileRepository profileRepository, TechnicianMapper technicianMapper) {
        this.technicianRepository = technicianRepository;
        this.profileRepository = profileRepository;
        this.technicianMapper = technicianMapper;
    }

    @Override
    public List<TechnicianDTO> getTechniciansForAdminByBikeShop() {
        Admin admin = adminProfileCheck();
        List<Technician> technicians = technicianRepository.findByBikeShopId(admin.getBikeShop().getId());
        return technicians.stream()
                .map(technicianMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteTechnicians(long technicianId) {
        var technicianProfile = technicianRepository.findById(technicianId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Technician not found"));
        technicianRepository.delete(technicianProfile);
    }

    @Override
    public UpdateTechnicianDto updateTechnician(long technicianId, UpdateTechnicianDto updateTechnicianDto) {
        var technician = technicianRepository.findById(technicianId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Technician not found"));

        technician.setFirstName(updateTechnicianDto.firstName());
        technician.setLastName(updateTechnicianDto.lastName());

        var updatedTechnician = technicianRepository.save(technician);
        return technicianMapper.toUpdateDto(updatedTechnician);
    }


    private Admin adminProfileCheck() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return (Admin) profileRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
    }
}
