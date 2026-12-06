package main.java.guessnumber.services;

import main.java.guessnumber.interfaces.NumberGenerator;

/** Завжди одне й те саме число. */
public final class ConstantNumberGenerator implements NumberGenerator {

    private final int value;

    public ConstantNumberGenerator(int value, int min, int max) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(
                    "Константа " + value + " поза діапазоном [" + min + ", " + max + "]");
        }
        this.value = value;
    }

    @Override
    public int generate() {
        return value;
    }
}
