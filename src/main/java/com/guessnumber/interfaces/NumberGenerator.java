package main.java.guessnumber.interfaces;

/**
 * Генерація загаданого числа. Єдина відповідальність — видати число,
 * без знання про гравця, консоль чи правила ходу.
 */
public interface NumberGenerator {

    int generate();
}
