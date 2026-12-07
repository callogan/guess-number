package main.java.guessnumber.interfaces;

/**
 * Вузький контракт виводу для того, хто зчитує припущення:
 * запросити ввід і повідомити про помилку. Без привітання, підказок і фіналу гри.
 */
public interface InputPrompter {

    void showPrompt(String message);

    void showMessage(String message);
}
