package domain.adapter;

/**
 * Adapter Pattern - Adapter that converts ExternalDeliveryAPI interface 
 * to our DeliveryService interface.
 * 
 * This adapter allows the pizza shop to use an external delivery API
 * without changing the existing code that expects DeliveryService interface.
 */
public class ExternalDeliveryAdapter implements DeliveryService {
    private final ExternalDeliveryAPI externalAPI;
    private static final double PIZZA_WEIGHT_KG = 1.2; // Average pizza box weight

    public ExternalDeliveryAdapter(ExternalDeliveryAPI externalAPI) {
        this.externalAPI = externalAPI;
    }

    @Override
    public void deliverOrder(String orderId, String customerAddress) {
        // Adapt our interface to the external API
        // Our system uses orderId and address, but external API needs itemCode, destination, priority
        String itemCode = "PIZZA-" + orderId;
        String priority = "STANDARD";
        
        System.out.println("[Adapter] Converting delivery request for order: " + orderId);
        externalAPI.shipItem(itemCode, customerAddress, priority);
    }

    @Override
    public String trackOrder(String orderId) {
        // Adapt the tracking call and translate the response
        String itemCode = "PIZZA-" + orderId;
        String externalStatus = externalAPI.getShipmentStatus(itemCode);
        
        // Translate external status format to our format
        return translateStatus(externalStatus);
    }

    @Override
    public double calculateDeliveryFee(String customerAddress) {
        // Extract zip code from address and use standard pizza weight
        String zipCode = extractZipCode(customerAddress);
        return externalAPI.computeShippingCost(zipCode, PIZZA_WEIGHT_KG);
    }
    
    private String translateStatus(String externalStatus) {
        // Convert external format "EXTERNAL_STATUS:IN_TRANSIT:itemCode" to our format
        if (externalStatus.contains("IN_TRANSIT")) {
            return "Your order is on the way!";
        } else if (externalStatus.contains("DELIVERED")) {
            return "Your order has been delivered!";
        } else if (externalStatus.contains("PREPARING")) {
            return "Your order is being prepared.";
        }
        return "Order status: Processing";
    }
    
    private String extractZipCode(String address) {
        // Simple extraction - in real scenario would parse properly
        String[] parts = address.split(" ");
        for (String part : parts) {
            if (part.matches("\\d{5}")) {
                return part;
            }
        }
        return "00000"; // Default zip code
    }
}
