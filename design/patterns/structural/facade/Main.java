package design.patterns.structural.facade;

public class Main {
    public static void main(String[] args) {
        OrderFacade shop = new OrderFacade();
        shop.placeOrder("Mobile", 100000);
    }
}
