package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.repository.BikeModelRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeOwnerRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BikeServiceJpa implements BikeService {
    BikeRepository bikeRepository;
    private final BikeOwnerRepository bikeOwnerRepository;
    private final BikeModelRepository bikeModelRepository;

    @Autowired
    public BikeServiceJpa(BikeRepository bikeRepository, BikeOwnerRepository bikeOwnerRepository, BikeModelRepository bikeModelRepository) {
        this.bikeRepository = bikeRepository;
        this.bikeOwnerRepository = bikeOwnerRepository;
        this.bikeModelRepository = bikeModelRepository;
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
    public boolean isAuthorized(long id) {
        return switch (SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()) {
            case "ROLE_BIKEOWNER" -> SecurityContextHolder.getContext().getAuthentication().getName()
                    .equals(String.valueOf(bikeRepository.findByIdWithBikeModelAndOwner(id).orElseThrow(() -> new RuntimeException("Bike with id " + id + " not found"))
                    .getOwner().getEmail()));
            case "ROLE_ADMIN", "ROLE_TECHNICIAN" -> bikeRepository.existsByIdAndEmployeeEmail(id, SecurityContextHolder.getContext().getAuthentication().getName());
            default -> throw new IllegalStateException("Unexpected role: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority());
        };
    }

    @Override
    public List<Bike> getBikesByAuthenthicationWithModelAndOwner() {
        return switch (SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()) {
            case "ROLE_SUPERADMIN" -> bikeRepository.findAllWithBikeModelAndOwner();
            case "ROLE_BIKEOWNER" -> bikeRepository.findBikesByOwnerEmailWithBikeModelAndOwner(SecurityContextHolder.getContext().getAuthentication().getName());
            case "ROLE_ADMIN", "ROLE_TECHNICIAN" -> bikeRepository.findBikesByEmployeeEmailWithBikeModelAndOwner(SecurityContextHolder.getContext().getAuthentication().getName());
            default -> throw new IllegalStateException("Unexpected role: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority());
        };
    }

    @Override
    public Optional<Bike> addBike(String chassisNumber, LocalDate productionDate, double mileage, double accuCapacity, long bikeModelId, long ownerId) {
        var bikeModel=bikeModelRepository.findById(bikeModelId);
        if(bikeModel.isEmpty()) {
            return Optional.empty();
        }
        var bikeOwner=bikeOwnerRepository.findById(ownerId);
        if(bikeOwner.isEmpty()) {
            return Optional.empty();
        }
        var bike= new Bike();
        bike.setChassisNumber(chassisNumber);
        bike.setProductionDate(productionDate);
        bike.setMileage(mileage);
        bike.setAccuCapacity(accuCapacity);
        bike.setBikeModel(bikeModel.get());
        bike.setOwner(bikeOwner.get());
        return Optional.of(bikeRepository.save(bike));
    }

    @Override
    public List<Bike> getBikesByBrandAndType(String brand, String type) {
        return bikeRepository.findBikeByBikeModelBrandAndType(brand,type);
    }

    @Override
    @Transactional
    public boolean updateBike(long id, String chassisNumber, LocalDate productionDate, double mileage, double accuCapacity,long bikeModelId, long ownerId) {
        var bikeOptional = bikeRepository.findById(id);
        if(bikeOptional.isEmpty()) {
            return false;
        }
        var bike = bikeOptional.get();
        bike.setChassisNumber(chassisNumber);
        bike.setProductionDate(productionDate);
        bike.setMileage(mileage);
        bike.setAccuCapacity(accuCapacity);
        bike.setBikeModel(bikeModelRepository.findById(bikeModelId).isEmpty() ? null : bikeModelRepository.findById(bikeModelId).get());
        bike.setOwner(bikeOwnerRepository.findById(ownerId).orElse(null));

        return true;
    }

}
