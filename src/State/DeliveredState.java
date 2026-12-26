package State;

public class DeliveredState implements OrderState {
    @Override
    public String toString() {
        return "Delivered";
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
        
        throw new UnsupportedOperationException("Unimplemented method 'deliver'");
    }
    
}
