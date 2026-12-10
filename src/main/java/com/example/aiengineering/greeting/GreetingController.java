package com.example.aiengineering.greeting;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Sample endpoint that shows the API standards: records, validation, and OpenAPI names. */
@RestController
@RequestMapping("/v1/greetings")
@Tag(name = "Greetings", description = "Sample endpoint that demonstrates the API standards")
public class GreetingController {

    static final String NAME_PATTERN = "^[A-Za-z][A-Za-z '-]{0,49}$";

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/{name}")
    @Operation(
            operationId = "getGreeting",
            summary = "Get a greeting for a name",
            description = "Returns a personalized greeting. The name must start with a letter and contain "
                    + "1 to 50 letters, spaces, apostrophes, or hyphens.")
    @ApiResponse(responseCode = "200", description = "Greeting returned")
    @ApiResponse(responseCode = "400", description = "The name does not match the allowed format")
    public GreetingResponse getGreeting(@PathVariable @Pattern(regexp = NAME_PATTERN) String name) {
        return greetingService.greet(name);
    }
}
