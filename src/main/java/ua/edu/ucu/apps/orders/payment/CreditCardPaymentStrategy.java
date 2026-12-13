package ua.edu.ucu.apps.orders.payment;

/** Pays with a 16-digit card number (spaces allowed) that passes the Luhn check; counts what was charged. */
public class CreditCardPaymentStrategy implements Payment {
    private static final int CARD_DIGITS = 16;

    private final boolean validCard;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.validCard = isValid(cardNumber);
    }

    @Override
    public boolean pay(double amount) {
        if (!validCard || !(amount > 0)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValid(String cardNumber) {
        if (cardNumber == null) {
            return false;
        }
        String digits = cardNumber.replace(" ", "");
        if (digits.length() != CARD_DIGITS || !digits.chars().allMatch(Character::isDigit)) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < CARD_DIGITS; i++) {
            int d = digits.charAt(CARD_DIGITS - 1 - i) - '0';
            if (i % 2 == 1) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            sum += d;
        }
        return sum % 10 == 0;
    }
}
