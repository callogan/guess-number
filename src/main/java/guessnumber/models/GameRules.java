package main.java.guessnumber.models;

/**
 * Межі діапазону та необов'язковий ліміт спроб.
 * Значення {@code attemptLimit == 0} означає гру до вгадування.
 */
public record GameRules(int min, int max, int attemptLimit) {

    public GameRules {
        if (min > max) {
            throw new IllegalArgumentException("Нижня межа має бути не більшою за верхню");
        }
        if (attemptLimit < 0) {
            throw new IllegalArgumentException("Ліміт спроб не може бути від'ємним");
        }
    }

    public static GameRules standard() {
        return new GameRules(1, 100, 0);
    }

    public boolean hasAttemptLimit() {
        return attemptLimit > 0;
    }
}
