package domain.adapter;

/**
 * Adapter Pattern - Target interface that our system expects.
 * Defines the delivery interface our pizza shop uses.
 */
public interface DeliveryService {
    void deliverOrder(String orderId, String customerAddress);
    String trackOrder(String orderId);
    double calculateDeliveryFee(String customerAddress);
}
