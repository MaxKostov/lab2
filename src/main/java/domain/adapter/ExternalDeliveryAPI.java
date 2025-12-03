package domain.adapter;

/**
 * Adapter Pattern - External third-party delivery service (Adaptee).
 * This simulates an external API with a different interface than what our system expects.
 */
public class ExternalDeliveryAPI {
    
    public void shipItem(String itemCode, String destination, String priority) {
        System.out.println("[External API] Shipping item " + itemCode + 
                          " to " + destination + " with priority: " + priority);
    }
    
    public String getShipmentStatus(String itemCode) {
        // Simulated external API response
        return "EXTERNAL_STATUS:IN_TRANSIT:" + itemCode;
    }
    
    public double computeShippingCost(String zipCode, double weightKg) {
        // External API calculates based on zip code and weight
        double baseCost = 3.50;
        double distanceFactor = zipCode.hashCode() % 10 * 0.1;
        return baseCost + distanceFactor + (weightKg * 0.5);
    }
    
    public boolean isServiceAvailable(String region) {
        // Simulated availability check
        return !region.toLowerCase().contains("remote");
    }
}
