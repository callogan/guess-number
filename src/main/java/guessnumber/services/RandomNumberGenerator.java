package main.java.guessnumber.services;

import java.util.Random;
import main.java.guessnumber.interfaces.NumberGenerator;

/** Випадкове число в закритому діапазоні {@code [min, max]}. */
public final class RandomNumberGenerator implements NumberGenerator {

    private final int min;
    private final int max;
    private final Random random;

    public RandomNumberGenerator(int min, int max) {
        this(min, max, new Random());
    }

    public RandomNumberGenerator(int min, int max, Random random) {
        if (min > max) {
            throw new IllegalArgumentException("Нижня межа має бути не більшою за верхню");
        }
        if (random == null) {
            throw new IllegalArgumentException("Random не може бути null");
        }
        this.min = min;
        this.max = max;
        this.random = random;
    }

    @Override
    public int generate() {
        return min + random.nextInt(max - min + 1);
    }
}
