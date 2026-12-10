package com.example.aiengineering.greeting;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Greeting service")
class GreetingServiceTest {

    private final GreetingService service = new GreetingService();

    @Test
    @DisplayName("Greets a plain name with the expected message")
    void greetsPlainName() {
        GreetingResponse response = service.greet("Ada");

        assertThat(response.name()).isEqualTo("Ada");
        assertThat(response.message()).isEqualTo("Hello, Ada!");
    }

    @Test
    @DisplayName("Removes surrounding whitespace from the name")
    void trimsSurroundingWhitespace() {
        GreetingResponse response = service.greet("  Grace  ");

        assertThat(response.name()).isEqualTo("Grace");
        assertThat(response.message()).isEqualTo("Hello, Grace!");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    @DisplayName("Rejects null, empty, and whitespace-only names")
    void rejectsBlankName(String name) {
        assertThatThrownBy(() -> service.greet(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name must not be blank");
    }
}
