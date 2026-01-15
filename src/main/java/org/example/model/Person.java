package org.example.model;

public record Person(
        Long id,
        String firstName,
        String lastName,
        int age,
        Gender gender
) {
    public Person {
        if (isBlank(firstName)) {
            throw new IllegalArgumentException("First name cannot be empty");
        }

        if (isBlank(lastName)) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }

        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }

        firstName = normalize(firstName);
        lastName = normalize(lastName);
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private static String normalize(String value) {
        value = value.trim().toLowerCase();
        return value.substring(0, 1).toUpperCase() + value.substring(1);
    }
}
