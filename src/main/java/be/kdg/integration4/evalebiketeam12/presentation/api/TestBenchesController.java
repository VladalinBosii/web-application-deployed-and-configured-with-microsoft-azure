package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.*;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.TestBenchMapper;
import be.kdg.integration4.evalebiketeam12.service.TestBenchService;
import be.kdg.integration4.evalebiketeam12.service.TestBenchServiceJpa;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/test-benches")
public class TestBenchesController {
    TestBenchService testBenchService;
    TestBenchMapper testBenchMapper;
    public TestBenchesController(TestBenchService testBenchService, TestBenchMapper testBenchMapper) {
        this.testBenchService = testBenchService;
        this.testBenchMapper = testBenchMapper;
    }

    @GetMapping
    public ResponseEntity<List<TestBenchDto>> getTestBenches(){
        var testBenches = testBenchService.getTestBenchesByAuthenticationWithBikeShop();
        if (testBenches.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(testBenchMapper.toTestBenchDtoList(testBenches));
        }
    }

    @PostMapping
    public ResponseEntity<TestBenchDto> createTestBench(
            @RequestBody @Valid NewTestBenchDto newTestBench) {
        var createdTestBenchOptional=testBenchService.addTestBench(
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
        if(testBenchService.changeTestBench(id,updateTestBenchDto.bikeShopId())){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }

    }
}
