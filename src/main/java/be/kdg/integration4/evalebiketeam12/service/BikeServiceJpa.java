package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.NewBikeMapper;
import be.kdg.integration4.evalebiketeam12.repository.BikeModelRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeOwnerRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class BikeServiceJpa implements BikeService {
    BikeRepository bikeRepository;
    private final BikeOwnerRepository bikeOwnerRepository;
    private final BikeModelRepository bikeModelRepository;
    private final NewBikeMapper bikeMapper;

    @Autowired
    public BikeServiceJpa(BikeRepository bikeRepository, BikeOwnerRepository bikeOwnerRepository, BikeModelRepository bikeModelRepository, NewBikeMapper bikeMapper) {
        this.bikeRepository = bikeRepository;
        this.bikeOwnerRepository = bikeOwnerRepository;
        this.bikeModelRepository = bikeModelRepository;
        this.bikeMapper = bikeMapper;
    }

    @Override
    public List<Bike> getAllBikes() {
        return bikeRepository.findAll();
    }

    @Override
    public Optional<Bike> getBike(Long id) {
        return bikeRepository.findById(id);
    }

    @Override
    public Optional<Bike> getBikeWithBikeModelAndOwner(long id) {
        return bikeRepository.findByIdWithBikeModelAndOwner(id);
    }
    @Override
    public Optional<Bike> getBikeWithBikeModel(long id) {
        return bikeRepository.findByIdWithBikeModel(id);
    }

    @Override
    public boolean isAuthorized(Authentication authentication, long id) {
        String role = authentication.getAuthorities().iterator().next().getAuthority();
        return switch (role) {
            case "ROLE_BIKEOWNER" -> authentication.getName()
                    .equals(String.valueOf(bikeRepository.findByIdWithBikeModelAndOwner(id).orElseThrow(() -> new RuntimeException("Bike with id " + id + " not found"))
                    .getOwner().getEmail()));
            case "ROLE_ADMIN" -> bikeRepository.existsByIdAndAdminEmail(id, authentication.getName());
            case "ROLE_TECHNICIAN" -> bikeRepository.existsByIdAndTechnicianEmail(id, authentication.getName());
            default -> throw new IllegalStateException("Unexpected role: " + role);
        };
    }

    @Override
    public List<Bike> getBikesByAuthenthicationWithModelAndOwner() {
        return switch (SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()) {
            case "ROLE_SUPERADMIN" -> bikeRepository.findAllWithBikeModelAndOwner();
            case "ROLE_BIKEOWNER" -> bikeRepository.findBikesByOwnerEmailWithBikeModelAndOwner(SecurityContextHolder.getContext().getAuthentication().getName());
            case "ROLE_ADMIN" -> bikeRepository.findBikesByAdminEmailWithBikeModelAndOwner(SecurityContextHolder.getContext().getAuthentication().getName());
            case "ROLE_TECHNICIAN" -> bikeRepository.findBikesByTechnicianEmailWithBikeModelAndOwner(SecurityContextHolder.getContext().getAuthentication().getName());
            default -> throw new IllegalStateException("Unexpected role: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority());
        };
    }

    @Override
    public NewBikeDto createBike(NewBikeDto newBikeDto) {
        var model = bikeModelRepository.findById(newBikeDto.modelId())
                .orElseThrow(() -> new RuntimeException("Model with id " + newBikeDto.modelId() + " not found"));
        var owner = bikeOwnerRepository.findById(newBikeDto.ownerId())
                .orElseThrow(() -> new RuntimeException("Owner with id " + newBikeDto.ownerId() + " not found"));

        var newBike = new Bike();
        newBike.setBikeModel(model);
        newBike.setOwner(owner);
        newBike.setAccuCapacity(newBikeDto.accuCapacity());
        newBike.setMileage(newBikeDto.mileage());
        newBike.setChassisNumber(newBikeDto.chassisNumber());
        newBike.setProductionDate(newBikeDto.productionDate());
        return bikeMapper.toNewBike(bikeRepository.save(newBike));
    }
}
