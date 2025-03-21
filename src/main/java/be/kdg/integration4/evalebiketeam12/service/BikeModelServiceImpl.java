package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeModelDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeModelDtoMapper;
import be.kdg.integration4.evalebiketeam12.repository.BikeModelRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BikeModelServiceImpl implements BikeModelService {

    private final BikeModelRepository bikeModelRepository;
    private final BikeModelDtoMapper bikeModelDtoMapper;

    public BikeModelServiceImpl(BikeModelRepository bikeModelRepository, BikeModelDtoMapper bikeModelDtoMapper) {
        this.bikeModelRepository = bikeModelRepository;
        this.bikeModelDtoMapper = bikeModelDtoMapper;
    }

    @Override
    public List<BikeModelDto> getAllBikeModels() {
        var BikeModelDtoList = bikeModelRepository.findAll();
        return bikeModelDtoMapper.toBikeModelDtos(BikeModelDtoList);
    }
}
