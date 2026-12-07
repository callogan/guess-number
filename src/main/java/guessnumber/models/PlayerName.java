package main.java.guessnumber.models;

import main.java.guessnumber.interfaces.Named;

/**
 * Ім'я учасника як окремий об'єкт, а не метод гравця.
 */
public record PlayerName(String value) implements Named {

    public PlayerName {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Ім'я гравця не може бути порожнім");
        }
        value = value.trim();
    }

    @Override
    public String getName() {
        return value;
    }
}
