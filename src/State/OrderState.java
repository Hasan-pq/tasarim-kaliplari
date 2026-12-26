package State;

public interface OrderState {
    void approve(Order order);
    void ship(Order order);
    void deliver(Order order);
}
