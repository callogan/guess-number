package main.java.guessnumber.interfaces;

import main.java.guessnumber.models.Hint;

/**
 * Порівняння припущення із загаданим числом. Менеджер гри цим правилом не володіє.
 */
public interface GuessEvaluator {

    Hint evaluate(int guess, int target);
}
