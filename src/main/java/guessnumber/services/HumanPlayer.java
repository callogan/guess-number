package main.java.guessnumber.services;

import main.java.guessnumber.interfaces.InputPrompter;
import main.java.guessnumber.interfaces.Player;
import main.java.guessnumber.interfaces.UserInput;
import main.java.guessnumber.interfaces.GuessPrompt;

/**
 * Людина називає число через консоль. Не знає загаданого числа і не веде рахунок спроб.
 */
public final class HumanPlayer implements Player {

    private final UserInput input;
    private final InputPrompter prompter;
    private final GuessPrompt guessPrompt;
    private final int min;
    private final int max;

    public HumanPlayer(UserInput input,
                       InputPrompter prompter,
                       GuessPrompt guessPrompt,
                       int min,
                       int max) {
        if (input == null || prompter == null || guessPrompt == null) {
            throw new IllegalArgumentException("Залежності не можуть бути null");
        }
        if (min > max) {
            throw new IllegalArgumentException("Нижня межа має бути не більшою за верхню");
        }
        this.input = input;
        this.prompter = prompter;
        this.guessPrompt = guessPrompt;
        this.min = min;
        this.max = max;
    }

    @Override
    public int makeGuess() {
        while (true) {
            // Використовуємо інтерфейс замість прямої конкатенації рядків
            prompter.showPrompt(guessPrompt.getPrompt(min, max));

            String line = input.readLine();
            if (line == null) {
                prompter.showMessage("Потрібно ввести ціле число.");
                continue;
            }
            String trimmed = line.trim();
            try {
                int guess = Integer.parseInt(trimmed);
                if (guess < min || guess > max) {
                    prompter.showMessage("Число має бути в діапазоні від " + min + " до " + max + ".");
                    continue;
                }
                return guess;
            } catch (NumberFormatException exception) {
                prompter.showMessage("Потрібно ввести ціле число.");
            }
        }
    }
}
