package main.java.guessnumber.controllers;

import main.java.guessnumber.interfaces.GameView;
import main.java.guessnumber.interfaces.GuessEvaluator;
import main.java.guessnumber.interfaces.HintListener;
import main.java.guessnumber.interfaces.Named;
import main.java.guessnumber.interfaces.NumberGenerator;
import main.java.guessnumber.interfaces.Player;
import main.java.guessnumber.models.AttemptHistory;
import main.java.guessnumber.models.GameResult;
import main.java.guessnumber.models.GameRules;
import main.java.guessnumber.models.Hint;
import main.java.guessnumber.models.RoundOutcome;

/**
 * Веде одну партію: просить припущення, віддає перевірку оцінювачу,
 * показує результат через подання. Не знає, людина це чи ШІ і як саме отримано число.
 */
public final class GameManager {

    private final NumberGenerator generator;
    private final Player player;
    private final Named named;
    private final GameView view;
    private final GuessEvaluator evaluator;
    private final HintListener hintListener;
    private final GameRules rules;
    private final AttemptHistory history = new AttemptHistory();

    public GameManager(NumberGenerator generator,

                       Player player,
                       Named named,
                       GameView view,
                       GuessEvaluator evaluator,
                       HintListener hintListener,
                       GameRules rules) {
        if (generator == null || player == null || named == null || view == null
                || evaluator == null || hintListener == null || rules == null) {
            throw new IllegalArgumentException("Залежності менеджера гри не можуть бути null");
        }
        this.generator = generator;
        this.player = player;
        this.named = named;
        this.view = view;
        this.evaluator = evaluator;
        this.hintListener = hintListener;
        this.rules = rules;
    }

    public RoundOutcome startGame() {
        int target = generator.generate();
        if (target < rules.min() || target > rules.max()) {
            throw new IllegalStateException("Генератор повернув число поза діапазоном: " + target);
        }
        view.showWelcome(named.getName(), rules.min(), rules.max());
        while (true) {
            int guess = player.makeGuess();
            Hint hint = evaluator.evaluate(guess, target);
            history.record(guess, hint);
            hintListener.onHint(guess, hint);
            view.showGuess(history.count(), named.getName(), guess);
            view.showHint(hint);
            if (hint == Hint.CORRECT) {
                view.showGameOver(GameResult.WIN, history.count(), target);
                return new RoundOutcome(GameResult.WIN, target, history.count());
            }
            if (rules.hasAttemptLimit() && history.count() >= rules.attemptLimit()) {
                view.showGameOver(GameResult.LOSE, history.count(), target);
                return new RoundOutcome(GameResult.LOSE, target, history.count());
            }
        }
    }

    public AttemptHistory history() {
        return history;
    }
}
