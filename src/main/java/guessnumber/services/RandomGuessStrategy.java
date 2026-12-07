package main.java.guessnumber.services;

import java.util.Random;
import main.java.guessnumber.interfaces.GuessStrategy;
import main.java.guessnumber.models.Hint;

/**
 * Випадкове число всередині ще можливого діапазону.
 * Підказка звужує межі, тому стратегія завершується, а не блукає по всьому відрізку.
 */
public final class RandomGuessStrategy implements GuessStrategy {

    private final Random random;
    private int low;
    private int high;

    public RandomGuessStrategy(int min, int max) {
        this(min, max, new Random());
    }

    public RandomGuessStrategy(int min, int max, Random random) {
        if (min > max) {
            throw new IllegalArgumentException("Нижня межа має бути не більшою за верхню");
        }
        if (random == null) {
            throw new IllegalArgumentException("Random не може бути null");
        }
        this.low = min;
        this.high = max;
        this.random = random;
    }

    @Override
    public int nextGuess() {
        if (low >= high) {
            return low;
        }
        return low + random.nextInt(high - low + 1);
    }

    @Override
    public void narrow(int lastGuess, Hint hint) {
        switch (hint) {
            case HIGHER -> low = Math.max(low, lastGuess + 1);
            case LOWER -> high = Math.min(high, lastGuess - 1);
            case CORRECT -> {
                low = lastGuess;
                high = lastGuess;
            }
            default -> {
            }
        }
        if (low > high) {
            int collapsed = high;
            low = collapsed;
            high = collapsed;
        }
    }
}
