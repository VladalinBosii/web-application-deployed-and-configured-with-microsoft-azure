package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeOwnerDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeOwnerMapper;
import be.kdg.integration4.evalebiketeam12.repository.BikeOwnerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BikeOwnerServiceImpl implements BikeOwnerService {

    private final BikeOwnerRepository bikeOwnerRepository;
    private final BikeOwnerMapper bikeOwnerMapper;
    private final PasswordEncoder passwordEncoder;

    public BikeOwnerServiceImpl(BikeOwnerRepository bikeOwnerRepository, BikeOwnerMapper bikeOwnerMapper, PasswordEncoder passwordEncoder) {
        this.bikeOwnerRepository = bikeOwnerRepository;
        this.bikeOwnerMapper = bikeOwnerMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public BikeOwnerDto createBikeOwner(BikeOwnerDto bikeOwnerDto) {
        var bikeOwner = bikeOwnerMapper.toBikeOwner(bikeOwnerDto);

        String tempPassword = PasswordGeneratorService.generateTempPassword();
        bikeOwner.setPassword(passwordEncoder.encode(tempPassword));

        return bikeOwnerMapper.toBikeOwnerDto(bikeOwnerRepository.save(bikeOwner));
    }

    @Override
    public List<BikeOwnerDto> getAllBikeOwners() {
        var bikeOwners = bikeOwnerRepository.findAll();
        return bikeOwnerMapper.toBikeOwnerDtos(bikeOwners);
    }
}
