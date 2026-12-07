package ua.guessnumber.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import ua.guessnumber.interfaces.GameView;
import ua.guessnumber.interfaces.HintListener;
import ua.guessnumber.interfaces.InputPrompter;
import ua.guessnumber.interfaces.NumberGenerator;
import ua.guessnumber.interfaces.Player;
import ua.guessnumber.model.GameResult;
import ua.guessnumber.model.GameRules;
import ua.guessnumber.model.Hint;
import ua.guessnumber.model.PlayerName;
import ua.guessnumber.model.RoundOutcome;
import ua.guessnumber.service.ComparingGuessEvaluator;
import ua.guessnumber.service.ConstantNumberGenerator;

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