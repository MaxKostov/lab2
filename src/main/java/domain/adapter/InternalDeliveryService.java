package domain.adapter;

/**
 * Internal delivery service implementation - uses our standard interface.
 * This demonstrates that the same interface can have different implementations.
 */
public class InternalDeliveryService implements DeliveryService {
    
    @Override
    public void deliverOrder(String orderId, String customerAddress) {
        System.out.println("[Internal Delivery] Dispatching order " + orderId + 
                          " to " + customerAddress);
        System.out.println("[Internal Delivery] Our driver is on the way!");
    }

    @Override
    public String trackOrder(String orderId) {
        return "Order " + orderId + " is being delivered by our team!";
    }

    @Override
    public double calculateDeliveryFee(String customerAddress) {
        // Simple flat fee for internal delivery
        return 2.50;
    }
}
