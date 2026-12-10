package com.example.aiengineering;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
@DisplayName("Application startup")
class AiEngineeringApplicationTests {

    private final ApplicationContext context;

    AiEngineeringApplicationTests(ApplicationContext context) {
        this.context = context;
    }

    @Test
    @DisplayName("Application context starts")
    void contextLoads() {
        assertThat(context).isNotNull();
    }
}
