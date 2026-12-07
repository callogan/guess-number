package main.java.guessnumber.services;

import main.java.guessnumber.interfaces.GuessStrategy;
import main.java.guessnumber.interfaces.HintListener;
import main.java.guessnumber.interfaces.Player;
import main.java.guessnumber.models.Hint;

/**
 * ШІ не читає консоль. Наступне число дає стратегія, підказку стратегія звужує сама.
 */
public final class AiPlayer implements Player, HintListener {

    private final GuessStrategy strategy;

    public AiPlayer(GuessStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Стратегія не може бути null");
        }
        this.strategy = strategy;
    }

    @Override
    public int makeGuess() {
        return strategy.nextGuess();
    }

    @Override
    public void onHint(int guess, Hint hint) {
        strategy.narrow(guess, hint);
    }
}
