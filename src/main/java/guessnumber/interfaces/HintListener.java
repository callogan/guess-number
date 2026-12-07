package main.java.guessnumber.interfaces;

import main.java.guessnumber.models.Hint;

/**
 * Реакція на підказку. Людина її не потребує, ШІ звужує діапазон.
 * Метод не входить до {@link Player}, щоб не змушувати людину реалізовувати логіку ШІ.
 */
public interface HintListener {

    void onHint(int guess, Hint hint);

    static HintListener none() {
        return (guess, hint) -> {
        };
    }
}
