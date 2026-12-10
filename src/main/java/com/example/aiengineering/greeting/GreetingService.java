package com.example.aiengineering.greeting;

import org.springframework.stereotype.Service;

/** Builds greetings. Holds the business rule; knows nothing about HTTP. */
@Service
public class GreetingService {

    /**
     * Creates a greeting for the given name.
     *
     * @param name a non-blank name; surrounding whitespace is removed
     * @return the trimmed name and the greeting message
     * @throws IllegalArgumentException if the name is null or blank
     */
    public GreetingResponse greet(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        String trimmed = name.strip();
        return new GreetingResponse(trimmed, "Hello, " + trimmed + "!");
    }
}
