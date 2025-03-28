package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestBench;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestBenchDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TestBenchMapper {
    @Mapping(source="bikeShop.name", target="bikeShopName")
    TestBenchDto toTestBenchDto(TestBench testBench);
    List<TestBenchDto> toTestBenchDtoList(List<TestBench> testBenchList);
}
