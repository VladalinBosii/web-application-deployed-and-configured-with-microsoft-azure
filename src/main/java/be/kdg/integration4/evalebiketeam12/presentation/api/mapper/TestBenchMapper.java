package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestBench;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestBenchDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TestBenchMapper {
    TestBenchDto toTestBenchDto(TestBench testBench);
}
