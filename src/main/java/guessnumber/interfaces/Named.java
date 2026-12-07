package main.java.guessnumber.interfaces;

/**
 * Ідентифікація учасника. Окремо від {@link Player}, бо ім'я не потрібне,
 * щоб прийняти припущення.
 */
public interface Named {

    String getName();
}
