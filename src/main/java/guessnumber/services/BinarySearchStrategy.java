package main.java.guessnumber.services;

import main.java.guessnumber.interfaces.GuessStrategy;
import main.java.guessnumber.models.Hint;

/** Кожне припущення — середина поточного діапазону. */
public final class BinarySearchStrategy implements GuessStrategy {

    private int low;
    private int high;

    public BinarySearchStrategy(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Нижня межа має бути не більшою за верхню");
        }
        this.low = min;
        this.high = max;
    }

    @Override
    public int nextGuess() {
        return low + (high - low) / 2;
    }

    @Override
    public void narrow(int lastGuess, Hint hint) {
        switch (hint) {
            case HIGHER -> low = lastGuess + 1;
            case LOWER -> high = lastGuess - 1;
            case CORRECT -> {
                low = lastGuess;
                high = lastGuess;
            }
            default -> {
            }
        }
        clamp();
    }

    private void clamp() {
        if (low > high) {
            int collapsed = high;
            low = collapsed;
            high = collapsed;
        }
    }
}
