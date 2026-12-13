package ua.edu.ucu.apps.orders.mail;

/** A birthday letter. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Happy birthday from the flower shop! Come in this week for a bouquet at 20% off.";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
