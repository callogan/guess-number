package main.java.guessnumber.services;

import main.java.guessnumber.interfaces.GuessPrompt;

/**
 * Стандартна реалізація запрошення до вводу.
 */
public final class StandardGuessPrompt implements GuessPrompt {

    @Override
    public String getPrompt(int min, int max) {
        return "Введіть число від " + min + " до " + max + ": ";
    }
}