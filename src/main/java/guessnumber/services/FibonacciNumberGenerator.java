package main.java.guessnumber.services;

import java.util.ArrayList;
import java.util.List;
import main.java.guessnumber.interfaces.NumberGenerator;

/**
 * Детермінований генератор: число з послідовності Фібоначчі в межах діапазону.
 * Однаковий {@code sequenceIndex} завжди дає одне й те саме число.
 */
public final class FibonacciNumberGenerator implements NumberGenerator {

    private final int value;

    public FibonacciNumberGenerator(int sequenceIndex, int min, int max) {
        List<Integer> sequence = fibonacciBetween(min, max);
        if (sequence.isEmpty()) {
            throw new IllegalArgumentException(
                    "У діапазоні [" + min + ", " + max + "] немає чисел Фібоначчі");
        }
        int index = Math.floorMod(sequenceIndex, sequence.size());
        this.value = sequence.get(index);
    }

    @Override
    public int generate() {
        return value;
    }

    private static List<Integer> fibonacciBetween(int min, int max) {
        List<Integer> values = new ArrayList<>();
        int previous = 0;
        int current = 1;
        while (current <= max) {
            if (current >= min && (values.isEmpty() || values.get(values.size() - 1) != current)) {
                values.add(current);
            }
            int next = previous + current;
            previous = current;
            current = next;
        }
        return values;
    }
}
