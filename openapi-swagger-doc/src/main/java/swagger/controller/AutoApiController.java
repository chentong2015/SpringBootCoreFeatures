package swagger.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import swagger.swagger.AutomationApi;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/v1/imports", produces = APPLICATION_JSON_VALUE)
public class AutoApiController {

    @GetMapping
    @AutomationApi
    @Tag(name = AutomationApi.TAG_IMPORTS)
    @Operation(summary = "List imports",
            description = "Returns a page of imports that are still in progress or awaiting action. "
                    + "Pagination metadata is returned in the response headers.")
    @ApiResponse(responseCode = "200", description = "Page of imports")
    public ResponseEntity<String> listImports() {
        System.out.println("test auto api");
        return new ResponseEntity<>("Create OK", HttpStatus.OK);
    }
}
