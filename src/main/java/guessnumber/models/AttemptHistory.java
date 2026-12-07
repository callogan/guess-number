package main.java.guessnumber.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Журнал спроб однієї партії. Менеджер гри не зберігає список сам.
 */
public final class AttemptHistory {

    private final List<Attempt> attempts = new ArrayList<>();

    public void record(int guess, Hint hint) {
        attempts.add(new Attempt(attempts.size() + 1, guess, hint));
    }

    public int count() {
        return attempts.size();
    }

    public List<Attempt> all() {
        return Collections.unmodifiableList(attempts);
    }
}
