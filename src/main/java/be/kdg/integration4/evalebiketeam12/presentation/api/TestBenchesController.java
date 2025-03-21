package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewTestBenchDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestBenchDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateTechnicianDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateTestBenchDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.TestBenchMapper;
import be.kdg.integration4.evalebiketeam12.service.TestBenchServiceJpa;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/test-benches")
public class TestBenchesController {
    TestBenchServiceJpa testBenchServiceJpa;
    TestBenchMapper testBenchMapper;
    public TestBenchesController(TestBenchServiceJpa testBenchServiceJpa, TestBenchMapper testBenchMapper) {
        this.testBenchServiceJpa = testBenchServiceJpa;
        this.testBenchMapper = testBenchMapper;
    }
    @PostMapping
    public ResponseEntity<TestBenchDto> createTestBench(
            @RequestBody @Valid NewTestBenchDto newTestBench) {
        var createdTestBenchOptional=testBenchServiceJpa.addTestBench(
                newTestBench.bikeShopId(),
                newTestBench.productionDate(),
                newTestBench.version()
        );
        if (createdTestBenchOptional.isPresent()) {
            var createdTestBench = createdTestBenchOptional.get();
            return new ResponseEntity<>(
                    testBenchMapper.toTestBenchDto(createdTestBench),
                    CREATED // 201
            );
        } else {
            return ResponseEntity.badRequest().build(); // 400
        }
    }
    @PatchMapping("{id}")
    public ResponseEntity<Void> updateTestBench(@PathVariable long id,
                                                @RequestBody UpdateTestBenchDto updateTestBenchDto) {
        if(testBenchServiceJpa.changeTestBench(id,updateTestBenchDto.bikeShopId())){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }

    }
}
