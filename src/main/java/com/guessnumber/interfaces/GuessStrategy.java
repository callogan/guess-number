package main.java.guessnumber.interfaces;

import main.java.guessnumber.models.Hint;

/**
 * Алгоритм наступного припущення. ШІ-гравець лише делегує сюди хід.
 */
public interface GuessStrategy {

    int nextGuess();

    void narrow(int lastGuess, Hint hint);
}
