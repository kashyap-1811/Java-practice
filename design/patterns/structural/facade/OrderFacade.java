package design.patterns.structural.facade;

public class OrderFacade {
    private final Inventory inventory = new Inventory();
    private final Payment payment = new Payment();
    private final Delivery delivery = new Delivery();

    public void placeOrder(String item, int amount) {
        inventory.reserve(item);
        payment.charge(amount);
        delivery.schedule(item);
        System.out.println("Order placed");
    }
}
