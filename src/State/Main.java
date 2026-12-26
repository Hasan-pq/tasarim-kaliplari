package State;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        System.out.println("Current State: " + order.getState());

        order.approve();
        System.out.println("Current State: " + order.getState());

        order.ship();
        System.out.println("Current State: " + order.getState());

        order.deliver();
        System.out.println("Current State: " + order.getState());
    }
}
