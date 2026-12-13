package ua.edu.ucu.apps.orders.payment;

/** Pays from a PayPal account that looks like an e-mail address; counts what was charged. */
public class PayPalPaymentStrategy implements Payment {
    private static final String EMAIL = "[^@\\s]+@[^@\\s]+\\.[^@\\s]+";

    private final boolean validAccount;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        this.validAccount = email != null && email.matches(EMAIL);
    }

    @Override
    public boolean pay(double amount) {
        if (!validAccount || !(amount > 0)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }
}
