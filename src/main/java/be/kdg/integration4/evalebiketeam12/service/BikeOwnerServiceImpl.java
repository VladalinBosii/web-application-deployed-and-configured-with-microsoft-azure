package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.BikeOwner;
import be.kdg.integration4.evalebiketeam12.repository.BikeOwnerRepository;
import be.kdg.integration4.evalebiketeam12.repository.BikeShopRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BikeOwnerServiceImpl implements BikeOwnerService {

    private final BikeOwnerRepository bikeOwnerRepository;
    private final BikeShopRepository bikeShopRepository;
    private final PasswordEncoder passwordEncoder;

    public BikeOwnerServiceImpl(BikeOwnerRepository bikeOwnerRepository, PasswordEncoder passwordEncoder, BikeShopRepository bikeShopRepository) {
        this.bikeOwnerRepository = bikeOwnerRepository;
        this.passwordEncoder = passwordEncoder;
        this.bikeShopRepository = bikeShopRepository;
    }

    @Override
    @Transactional
    public Optional<BikeOwner> createBikeOwner(String firstName, String lastName, String email) {
        var bikeOwner = new BikeOwner();
        bikeOwner.setFirstName(firstName);
        bikeOwner.setLastName(lastName);
        bikeOwner.setEmail(email);
        bikeOwner.setPassword(passwordEncoder.encode(PasswordGeneratorService.generateTempPassword()));
        bikeOwner.addBikeShop(bikeShopRepository.findByTechnicianEmail(SecurityContextHolder.getContext().getAuthentication().getName()));
        return Optional.of(bikeOwnerRepository.save(bikeOwner));
    }

    @Override
    public List<BikeOwner> getAllBikeOwnersByAuthenthication() {
        return switch (SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority()) {
            case "ROLE_SUPERADMIN" -> bikeOwnerRepository.findAll();
            case "ROLE_ADMIN", "ROLE_TECHNICIAN" -> bikeOwnerRepository.findAllByEmployeeEmail(SecurityContextHolder.getContext().getAuthentication().getName());
            default -> throw new IllegalStateException("Unexpected role: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority());
        };
    }

    @Override
    @Transactional
    public boolean changeBikeOwner(long id, String email, String firstName, String lastName) {
        var bikeOwnerOptional=bikeOwnerRepository.findById(id);
        if (bikeOwnerOptional.isEmpty()) {
            return false;
        }
        var bikeOwner = bikeOwnerOptional.get();
        bikeOwner.setEmail(email);
        bikeOwner.setFirstName(firstName);
        bikeOwner.setLastName(lastName);
        bikeOwnerRepository.save(bikeOwner);
        return true;
    }

    @Override
    public boolean isAuthorized(long id) {
        return bikeOwnerRepository.existsByIdAndEmployeeEmail(id, SecurityContextHolder.getContext().getAuthentication().getName());
    }
}
