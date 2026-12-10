package com.example.aiengineering.greeting;

/**
 * Response payload for a greeting.
 *
 * @param name the name that was greeted, trimmed
 * @param message the greeting text
 */
public record GreetingResponse(String name, String message) {}
