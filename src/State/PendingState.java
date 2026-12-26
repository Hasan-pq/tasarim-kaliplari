package State;

public class PendingState implements OrderState {
    @Override
    public String toString() {
        return "Pending";
    }

    @Override
    public void approve(Order order) {
        order.setState(new ApprovedState());
    }

    @Override
    public void ship(Order order) {
        throw new UnsupportedOperationException("Unimplemented method 'ship'");
    }

    @Override
    public void deliver(Order order) {
        throw new UnsupportedOperationException("Unimplemented method 'deliver'");
    }
    
}
