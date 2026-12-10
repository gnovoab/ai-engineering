package com.example.aiengineering;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@ActiveProfiles("dev")
@DisplayName("Platform endpoints in the dev profile")
class PlatformEndpointsIntegrationTest {

    private static final MediaType OPENAPI_YAML = MediaType.parseMediaType("application/vnd.oai.openapi");

    private final RestTestClient client;

    @Autowired
    PlatformEndpointsIntegrationTest(RestTestClient client) {
        this.client = client;
    }

    @Test
    @DisplayName("Health endpoint reports UP")
    void healthEndpointReportsUp() {
        client.get()
                .uri("/actuator/health")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.status")
                .isEqualTo("UP");
    }

    @Test
    @DisplayName("OpenAPI JSON document is served as OpenAPI 3.1")
    void openApiJsonIsAvailable() {
        client.get()
                .uri("/v3/api-docs")
                .exchange()
                .expectStatus()
                .isOk()
                .expectHeader()
                .contentType(MediaType.APPLICATION_JSON)
                .expectBody()
                .jsonPath("$.openapi")
                .isEqualTo("3.1.0");
    }

    @Test
    @DisplayName("OpenAPI YAML document is served as OpenAPI 3.1")
    void openApiYamlIsAvailable() {
        client.get()
                .uri("/v3/api-docs.yaml")
                .exchange()
                .expectStatus()
                .isOk()
                .expectHeader()
                .contentType(OPENAPI_YAML)
                .expectBody(String.class)
                .consumeWith(result -> assertThat(result.getResponseBody()).startsWith("openapi: 3.1.0"));
    }

    @Test
    @DisplayName("Swagger UI HTML page loads")
    void swaggerUiHtmlLoads() {
        client.get()
                .uri("/swagger-ui.html")
                .exchange()
                .expectStatus()
                .isFound()
                .expectHeader()
                .location("/swagger-ui/index.html");

        client.get()
                .uri("/swagger-ui/index.html")
                .exchange()
                .expectStatus()
                .isOk()
                .expectHeader()
                .contentTypeCompatibleWith(MediaType.TEXT_HTML)
                .expectBody(String.class)
                .consumeWith(result -> assertThat(result.getResponseBody()).contains("<title>Swagger UI</title>"));
    }
}
