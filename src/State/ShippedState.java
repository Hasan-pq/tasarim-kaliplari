package State;

public class ShippedState implements OrderState {
    @Override
    public String toString() {
        return "Shipped";
    }

    @Override
    public void approve(Order order) {
  
        throw new UnsupportedOperationException("Unimplemented method 'approve'");
    }

    @Override
    public void ship(Order order) {

        throw new UnsupportedOperationException("Unimplemented method 'ship'");
    }

    @Override
    public void deliver(Order order) {

        order.setState(new DeliveredState());
    }
    
}
