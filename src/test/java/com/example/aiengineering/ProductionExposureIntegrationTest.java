package com.example.aiengineering;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@DisplayName("Endpoint exposure without the dev profile")
class ProductionExposureIntegrationTest {

    private final RestTestClient client;

    @Autowired
    ProductionExposureIntegrationTest(RestTestClient client) {
        this.client = client;
    }

    @Test
    @DisplayName("Health endpoint stays available")
    void healthEndpointIsAvailable() {
        client.get().uri("/actuator/health").exchange().expectStatus().isOk();
    }

    @Test
    @DisplayName("OpenAPI JSON document is hidden")
    void openApiJsonIsHidden() {
        client.get().uri("/v3/api-docs").exchange().expectStatus().isNotFound();
    }

    @Test
    @DisplayName("OpenAPI YAML document is hidden")
    void openApiYamlIsHidden() {
        client.get().uri("/v3/api-docs.yaml").exchange().expectStatus().isNotFound();
    }

    @Test
    @DisplayName("Swagger UI is hidden")
    void swaggerUiIsHidden() {
        client.get().uri("/swagger-ui.html").exchange().expectStatus().isNotFound();
    }

    @Test
    @DisplayName("Prometheus metrics endpoint is hidden")
    void prometheusEndpointIsHidden() {
        client.get().uri("/actuator/prometheus").exchange().expectStatus().isNotFound();
    }
}
