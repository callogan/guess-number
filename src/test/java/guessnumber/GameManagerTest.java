package test.java.guessnumber;

import static org.junit.jupiter.api.Assertions.assertEquals;

import main.java.guessnumber.controllers.GameManager;
import org.junit.jupiter.api.Test;
import main.java.guessnumber.interfaces.GameView;
import main.java.guessnumber.interfaces.HintListener;
import main.java.guessnumber.interfaces.NumberGenerator;
import main.java.guessnumber.interfaces.Player;
import main.java.guessnumber.models.GameResult;
import main.java.guessnumber.models.GameRules;
import main.java.guessnumber.models.Hint;
import main.java.guessnumber.models.PlayerName;
import main.java.guessnumber.models.RoundOutcome;
import main.java.guessnumber.services.ComparingGuessEvaluator;
import main.java.guessnumber.services.ConstantNumberGenerator;

class GameManagerTest {

    /** Мінімальний «німий» view: нічого не друкує, лише задовольняє контракт. */
    private static GameView silentView() {
        return new GameView() {
            @Override public void showWelcome(String n, int min, int max) {}
            @Override public void showGuess(int attempt, String n, int g) {}
            @Override public void showHint(Hint hint) {}
            @Override public void showGameOver(GameResult r, int attempts, int target) {}
            @Override public void showPrompt(String message) {}
            @Override public void showMessage(String message) {}
        };
    }

    @Test
    void aiWinsOnFirstAttemptWhenGuessEqualsTarget() {
        // target = 42, гравець одразу називає 42
        NumberGenerator generator = new ConstantNumberGenerator(42, 1, 100);
        Player player = () -> 42;
        GameRules rules = GameRules.standard();

        GameManager manager = new GameManager(
                generator,
                player,
                new PlayerName("Тест"),
                silentView(),
                new ComparingGuessEvaluator(),
                HintListener.none(),
                rules
        );

        RoundOutcome outcome = manager.startGame();

        assertEquals(GameResult.WIN, outcome.result());
        assertEquals(42, outcome.target());
        assertEquals(1, outcome.attempts());
        assertEquals(1, manager.history().count());
    }
}