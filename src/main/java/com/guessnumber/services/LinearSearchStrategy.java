package main.java.guessnumber.services;

import main.java.guessnumber.interfaces.GuessStrategy;
import main.java.guessnumber.models.Hint;

/** Крок на одиницю від попереднього припущення в бік підказки. */
public final class LinearSearchStrategy implements GuessStrategy {

    private final int min;
    private final int max;
    private int next;

    public LinearSearchStrategy(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Нижня межа має бути не більшою за верхню");
        }
        this.min = min;
        this.max = max;
        this.next = min;
    }

    @Override
    public int nextGuess() {
        return next;
    }

    @Override
    public void narrow(int lastGuess, Hint hint) {
        switch (hint) {
            case HIGHER -> next = lastGuess + 1;
            case LOWER -> next = lastGuess - 1;
            case CORRECT -> next = lastGuess;
            default -> {
            }
        }
        if (next < min) {
            next = min;
        }
        if (next > max) {
            next = max;
        }
    }
}
