package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Test;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)

public interface TestMapper {

    @Mapping(source = "bike.chassisNumber", target = "chassisNumber")
    @Mapping(source = "bike.productionDate", target = "productionDate")
    @Mapping(source = "bike.mileage", target = "mileage")
    @Mapping(source = "bike.accuCapacity", target = "accuCapacity")
    @Mapping(source = "bike.bikeModel.brand", target = "brand")
    @Mapping(source = "bike.bikeModel.type", target = "type")
    @Mapping(source = "bike.bikeModel.bikeSize", target = "bikeSize")
    @Mapping(source = "bike.bikeModel.gearType", target = "gearType")
    @Mapping(source = "bike.bikeModel.engineType", target = "engineType")
    @Mapping(source = "bike.bikeModel.powertrain", target = "powertrain")
    @Mapping(source = "bike.bikeModel.maxSupport", target = "maxSupport")
    @Mapping(source = "bike.bikeModel.enginePowerMax", target = "enginePowerMax")
    @Mapping(source = "bike.bikeModel.enginePowerNominal", target = "enginePowerNominal")
    @Mapping(source = "bike.bikeModel.engineTorque", target = "engineTorque")
    @Mapping(source = "bikeCondition.tires", target = "tires")
    @Mapping(source = "bikeCondition.bell", target = "bell")
    @Mapping(source = "bikeCondition.cranks", target = "cranks")
    @Mapping(source = "bikeCondition.elWiring", target = "elWiring")
    @Mapping(source = "bikeCondition.frame", target = "frame")
    @Mapping(source = "bikeCondition.handles", target = "handles")
    @Mapping(source = "bikeCondition.chain", target = "chain")
    @Mapping(source = "bikeCondition.pedals", target = "pedals")
    @Mapping(source = "bikeCondition.reflectors", target = "reflectors")
    @Mapping(source = "bikeCondition.breakPads", target = "breakPads")
    @Mapping(source = "bikeCondition.breakLevers", target = "breakLevers")
    @Mapping(source = "bikeCondition.breakCables", target = "breakCables")
    @Mapping(source = "bikeCondition.breakDisks", target = "breakDisks")
    @Mapping(source = "bikeCondition.gearCables", target = "gearCables")
    @Mapping(source = "bikeCondition.mudguards", target = "mudguards")
    @Mapping(source = "bikeCondition.stem", target = "stem")
    @Mapping(source = "bikeCondition.rearGear", target = "rearGear")
    @Mapping(source = "bikeCondition.frontGear", target = "frontGear")
    @Mapping(source = "bikeCondition.rimsAndSpokes", target = "rimsAndSpokes")
    @Mapping(source = "bikeCondition.rearSuspension", target = "rearSuspension")
    @Mapping(source = "bikeCondition.frontSuspension", target = "frontSuspension")
    @Mapping(source = "bikeCondition.saddle", target = "saddle")
    @Mapping(source = "bikeCondition.rearLights", target = "rearLights")
    @Mapping(source = "bikeCondition.rearBreak", target = "rearBreak")
    @Mapping(source = "bikeCondition.derailleurGears", target = "derailleurGears")
    @Mapping(source = "bikeCondition.display", target = "display")
    @Mapping(source = "bikeCondition.gsmHolder", target = "gsmHolder")
    @Mapping(source = "bikeCondition.hubGear", target = "hubGear")
    @Mapping(source = "bikeCondition.headLights", target = "headLights")
    @Mapping(source = "bikeCondition.frontBreak", target = "frontBreak")
    @Mapping(source = "bikeCondition.saddleSuspension", target = "saddleSuspension")
    @Mapping(source = "bikeCondition.comment", target = "comment")
    ReportDto toReportDto(Test test);
    List<ReportDto> toReportDtoList(List<Test> tests);
}
