package main.java.guessnumber.services;

import java.util.NoSuchElementException;
import java.util.Scanner;
import main.java.guessnumber.interfaces.GameView;
import main.java.guessnumber.interfaces.UserInput;
import main.java.guessnumber.models.GameResult;
import main.java.guessnumber.models.Hint;

/**
 * Консольний адаптер. Реалізує і вивід, і читання рядка, але клієнти залежать
 * лише від потрібного їм інтерфейсу: менеджер — від {@link GameView},
 * людина — від {@link UserInput}.
 */
public final class ConsoleGameDisplay implements GameView, UserInput {

    private final Scanner scanner;

    public ConsoleGameDisplay() {
        this(new Scanner(System.in));
    }

    public ConsoleGameDisplay(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner не може бути null");
        }
        this.scanner = scanner;
    }

    @Override
    public String readLine() {
        if (!scanner.hasNextLine()) {
            throw new NoSuchElementException("Ввід завершено");
        }
        return scanner.nextLine();
    }

    @Override
    public void showWelcome(String playerName, int min, int max) {
        System.out.println();
        System.out.println("Гра «Вгадай число»");
        System.out.println("Гравець: " + playerName);
        System.out.println("Загадано число від " + min + " до " + max + ".");
        System.out.println("Після кожної спроби буде підказка: більше, менше або вгадано.");
    }

    @Override
    public void showPrompt(String message) {
        System.out.print(message);
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showGuess(int attempt, String playerName, int guess) {
        System.out.println("Спроба " + attempt + ". " + playerName + ": " + guess);
    }

    @Override
    public void showHint(Hint hint) {
        System.out.println(switch (hint) {
            case HIGHER -> "Більше";
            case LOWER -> "Менше";
            case CORRECT -> "Вгадано";
        });
    }

    @Override
    public void showGameOver(GameResult result, int attempts, int target) {
        if (result == GameResult.WIN) {
            System.out.println("Перемога. Загадане число: " + target + ". Спроб: " + attempts + ".");
        } else {
            System.out.println("Поразка. Загадане число: " + target + ". Спроб: " + attempts + ".");
        }
    }
}
