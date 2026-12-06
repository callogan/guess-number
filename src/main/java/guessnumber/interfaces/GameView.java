package main.java.guessnumber.interfaces;

import main.java.guessnumber.models.GameResult;
import main.java.guessnumber.models.Hint;

/**
 * Вивід стану гри. Читання з консолі сюди не входить — це {@link UserInput}.
 */
public interface GameView extends InputPrompter {

    void showWelcome(String playerName, int min, int max);

    void showGuess(int attempt, String playerName, int guess);

    void showHint(Hint hint);

    void showGameOver(GameResult result, int attempts, int target);
}
