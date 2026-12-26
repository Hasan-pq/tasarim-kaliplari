package State;

public class Order {
    private OrderState state;

    public Order() {
        this.state = new PendingState();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public OrderState getState() {
        return state;
    }
    public void approve() {
        state.approve(this);
    }
    public void ship() {
        state.ship(this);
    }
    public void deliver() {
        state.deliver(this);
    }

    @Override
    public String toString() {
        return "Order is currently in " + state.toString() + " state.";
    }
}
