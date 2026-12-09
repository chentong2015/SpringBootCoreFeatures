package swagger.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import swagger.swagger.AutomationApi;

@RestController
@RequestMapping("/v1/test")
public class OpenApiFilterTestController {

    @AutomationApi
    @GetMapping("/automation")
    public String automationApi() {
        return "automation";
    }

    @GetMapping("/normal")
    public String normalApi() {
        return "normal";
    }
}