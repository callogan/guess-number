package main.java.guessnumber.interfaces;


/**
 * Контракт для формування тексту запрошення до вводу.
 * Дозволяє змінювати текст (наприклад, для локалізації) без зміни логіки гравця.
 */
public interface GuessPrompt {

    /**
     * Повертає рядок-запрошення для вводу числа.
     */
    String getPrompt(int min, int max);
}