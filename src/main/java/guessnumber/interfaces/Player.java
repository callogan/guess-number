package main.java.guessnumber.interfaces;

/**
 * Гравець уміє лише назвати припущення.
 * Ім'я винесене в {@link Named}: одна роль — одне питання до інтерфейсу (SRP, ISP).
 */
public interface Player {

    int makeGuess();
}
