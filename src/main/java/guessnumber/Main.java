package main.java.guessnumber;

import main.java.guessnumber.controllers.GameManager;
import main.java.guessnumber.interfaces.GuessEvaluator;
import main.java.guessnumber.interfaces.GuessStrategy;
import main.java.guessnumber.interfaces.HintListener;
import main.java.guessnumber.interfaces.NumberGenerator;
import main.java.guessnumber.interfaces.Player;
import main.java.guessnumber.models.GameRules;
import main.java.guessnumber.models.PlayerName;
import main.java.guessnumber.models.RoundOutcome;
import main.java.guessnumber.services.AiPlayer;
import main.java.guessnumber.services.BinarySearchStrategy;
import main.java.guessnumber.services.ComparingGuessEvaluator;
import main.java.guessnumber.services.ConsoleGameDisplay;
import main.java.guessnumber.services.ConstantNumberGenerator;
import main.java.guessnumber.services.FibonacciNumberGenerator;
import main.java.guessnumber.services.HumanPlayer;
import main.java.guessnumber.services.LinearSearchStrategy;
import main.java.guessnumber.services.RandomGuessStrategy;
import main.java.guessnumber.services.RandomNumberGenerator;

/**
 * Корінь композиції. Єдине місце, де обираються конкретні класи.
 * Щоб змінити генератор, гравця або стратегію ШІ, достатньо зібрати інші реалізації тут.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        ConsoleGameDisplay console = new ConsoleGameDisplay();
        GameRules rules = GameRules.standard();
        boolean again = true;
        while (again) {
            int mode = askMode(console);
            play(mode, console, rules);
            console.showMessage("Зіграти ще раз? (так/ні)");
            again = isYes(console.readLine());
        }
        console.showMessage("Дякуємо за гру.");
    }

    private static int askMode(ConsoleGameDisplay console) {
        while (true) {
            console.showMessage("");
            console.showMessage("Оберіть режим:");
            console.showMessage("1 — людина, випадкове число");
            console.showMessage("2 — ШІ, бінарний пошук, випадкове число");
            console.showMessage("3 — ШІ, лінійний пошук, константа 42");
            console.showMessage("4 — ШІ, випадковий пошук, число Фібоначчі");
            console.showPrompt("Режим: ");
            String line = console.readLine();
            if (line == null) {
                continue;
            }
            switch (line.trim()) {
                case "1", "2", "3", "4" -> {
                    return Integer.parseInt(line.trim());
                }
                default -> console.showMessage("Введіть число від 1 до 4.");
            }
        }
    }

    private static RoundOutcome play(int mode, ConsoleGameDisplay console, GameRules rules) {
        GuessEvaluator evaluator = new ComparingGuessEvaluator();
        return switch (mode) {
            case 1 -> playHuman(console, rules, evaluator);
            case 2 -> playAi(
                    console,
                    rules,
                    evaluator,
                    new RandomNumberGenerator(rules.min(), rules.max()),
                    new BinarySearchStrategy(rules.min(), rules.max()),
                    "ШІ (бінарний пошук)");
            case 3 -> playAi(
                    console,
                    rules,
                    evaluator,
                    new ConstantNumberGenerator(42, rules.min(), rules.max()),
                    new LinearSearchStrategy(rules.min(), rules.max()),
                    "ШІ (лінійний пошук)");
            case 4 -> playAi(
                    console,
                    rules,
                    evaluator,
                    new FibonacciNumberGenerator(7, rules.min(), rules.max()),
                    new RandomGuessStrategy(rules.min(), rules.max()),
                    "ШІ (випадковий пошук)");
            default -> throw new IllegalArgumentException("Невідомий режим: " + mode);
        };
    }

    private static RoundOutcome playHuman(ConsoleGameDisplay console,
                                          GameRules rules,
                                          GuessEvaluator evaluator) {
        console.showPrompt("Ваше ім'я: ");
        String rawName = console.readLine();
        String name = rawName == null || rawName.isBlank() ? "Гравець" : rawName.trim();
        Player player = new HumanPlayer(console, console, rules.min(), rules.max());
        return new GameManager(
                new RandomNumberGenerator(rules.min(), rules.max()),
                player,
                new PlayerName(name),
                console,
                evaluator,
                HintListener.none(),
                rules
        ).startGame();
    }

    private static RoundOutcome playAi(ConsoleGameDisplay console,
                                       GameRules rules,
                                       GuessEvaluator evaluator,
                                       NumberGenerator generator,
                                       GuessStrategy strategy,
                                       String name) {
        AiPlayer ai = new AiPlayer(strategy);
        return new GameManager(
                generator,
                ai,
                new PlayerName(name),
                console,
                evaluator,
                ai,
                rules
        ).startGame();
    }

    private static boolean isYes(String answer) {
        if (answer == null) {
            return false;
        }
        return switch (answer.trim().toLowerCase()) {
            case "так", "т", "yes", "y" -> true;
            default -> false;
        };
    }
}
