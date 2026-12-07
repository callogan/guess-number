package main.java.guessnumber.services;

import main.java.guessnumber.interfaces.GuessEvaluator;
import main.java.guessnumber.models.Hint;
public final class ComparingGuessEvaluator implements GuessEvaluator {

    @Override
    public Hint evaluate(int guess, int target) {
        if (guess == target) {
            return Hint.CORRECT;
        }
        if (target > guess) {
            return Hint.HIGHER;
        }
        return Hint.LOWER;
    }
}
