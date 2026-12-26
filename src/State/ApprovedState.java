package State;

public class ApprovedState implements OrderState {
    @Override
    public String toString() {
        return "Approved";
    }

    @Override
    public void approve(Order order) {
        throw new UnsupportedOperationException("Unimplemented method 'approve'");
    }

    @Override
    public void ship(Order order) {
        order.setState(new ShippedState());
    }

    @Override
    public void deliver(Order order) {
        throw new UnsupportedOperationException("Unimplemented method 'deliver'");
    }
    
}
