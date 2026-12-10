package com.example.aiengineering.greeting;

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
@DisplayName("Greeting endpoint")
class GreetingControllerIntegrationTest {

    private final RestTestClient client;

    @Autowired
    GreetingControllerIntegrationTest(RestTestClient client) {
        this.client = client;
    }

    @Test
    @DisplayName("Returns a greeting for a valid name")
    void returnsGreetingForValidName() {
        client.get()
                .uri("/v1/greetings/Ada")
                .exchange()
                .expectStatus()
                .isOk()
                .expectHeader()
                .contentType(MediaType.APPLICATION_JSON)
                .expectBody()
                .jsonPath("$.name")
                .isEqualTo("Ada")
                .jsonPath("$.message")
                .isEqualTo("Hello, Ada!");
    }

    @Test
    @DisplayName("Rejects a name that contains digits with 400 Bad Request")
    void rejectsNameWithDigits() {
        client.get().uri("/v1/greetings/R2D2").exchange().expectStatus().isBadRequest();
    }

    @Test
    @DisplayName("Publishes the getGreeting operation with its summary in the OpenAPI document")
    void publishesOperationNamesInOpenApiDocument() {
        client.get()
                .uri("/v3/api-docs")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(String.class)
                .consumeWith(result -> {
                    String body = result.getResponseBody();
                    assertThat(body).contains("\"operationId\":\"getGreeting\"");
                    assertThat(body).contains("\"summary\":\"Get a greeting for a name\"");
                    assertThat(body).contains("\"Greetings\"");
                });
    }
}
