package test.java.guessnumber;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import main.java.guessnumber.services.HumanPlayer;
import org.junit.jupiter.api.Test;
import main.java.guessnumber.interfaces.InputPrompter;
import main.java.guessnumber.interfaces.UserInput;

class HumanPlayerTest {

    /** Ввід із черги заздалегідь заданих рядків. */
    private static UserInput inputOf(String... lines) {
        Deque<String> queue = new ArrayDeque<>(List.of(lines));
        return queue::poll;
    }

    /** Prompter, що збирає повідомлення про помилки. */
    private static final class RecordingPrompter implements InputPrompter {
        final List<String> messages = new ArrayList<>();
        @Override public void showPrompt(String message) {}
        @Override public void showMessage(String message) { messages.add(message); }
    }

    @Test
    void skipsInvalidInputAndReturnsFirstValidGuess() {
        UserInput input = inputOf("abc", "200", "42");
        RecordingPrompter prompter = new RecordingPrompter();
        HumanPlayer player = new HumanPlayer(input, prompter, (min, max) -> "Введіть число: ", 1, 100);

        int guess = player.makeGuess();

        assertEquals(42, guess);
        // Два некоректні вводи → два повідомлення про помилку
        assertEquals(2, prompter.messages.size());
        assertTrue(prompter.messages.stream().anyMatch(m -> m.contains("ціле число")));
        assertTrue(prompter.messages.stream().anyMatch(m -> m.contains("діапазоні")));
    }
}