package ua.edu.ucu.apps.orders.order;

/** An observer of our own: prints a log line on every status change. Order did not change for it. */
public class LogOrderObserver implements OrderObserver {
    @Override
    public void update(Order order, OrderStatus status) {
        System.out.println("[log] order #" + order.getId() + " -> " + status);
    }
}
