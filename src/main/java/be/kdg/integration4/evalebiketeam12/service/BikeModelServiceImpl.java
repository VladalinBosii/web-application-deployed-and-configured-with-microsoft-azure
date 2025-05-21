package be.kdg.integration4.evalebiketeam12.service;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeModel;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Powertrain;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.Size;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeModelDtoMapper;
import be.kdg.integration4.evalebiketeam12.repository.BikeModelRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class BikeModelServiceImpl implements BikeModelService {

    private final BikeModelRepository bikeModelRepository;

    public BikeModelServiceImpl(BikeModelRepository bikeModelRepository) {
        this.bikeModelRepository = bikeModelRepository;
    }

    @Override
    public List<BikeModel> getAllBikeModels() {
        return bikeModelRepository.findAll();
    }

    @Override
    public Optional<BikeModel> addBikeModel(String brand, String type, Size bikeSize, String gearType, String engineType, Powertrain powertrain, double maxSupport, double enginePowerMax, double enginePowerNominal, double engineTorque) {
        var newBikeModel= new BikeModel();
        newBikeModel.setBrand(brand);
        newBikeModel.setType(type);
        newBikeModel.setBikeSize(bikeSize);
        newBikeModel.setGearType(gearType);
        newBikeModel.setEngineType(engineType);
        newBikeModel.setPowertrain(powertrain);
        newBikeModel.setMaxSupport(maxSupport);
        newBikeModel.setEnginePowerMax(enginePowerMax);
        newBikeModel.setEnginePowerNominal(enginePowerNominal);
        newBikeModel.setEngineTorque(engineTorque);
        return Optional.of(bikeModelRepository.save(newBikeModel));
    }

    @Override
    public Map<String, List<String>> getAvailableBrandsAndTypes() {
        List<String> brands = bikeModelRepository.findAllBrands();
        List<String> types = bikeModelRepository.findAllTypes();
        return Map.of(
                "brands", brands,
                "types", types
        );
    }


}
