package be.pxl.demodep.api;

import be.pxl.demodep.domain.HomeAddress;
import be.pxl.demodep.service.DummyDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private final DummyDataService dummyDataService;

    public DemoController(DummyDataService dummyDataService) {
        this.dummyDataService = dummyDataService;
    }

    @GetMapping("address")
    public HomeAddress startSession() {
        return dummyDataService.createRandomAddress();
    }
}
