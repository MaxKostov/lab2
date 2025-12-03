package domain.facade;

import domain.adapter.DeliveryService;
import domain.decorator.ExtraCheeseDecorator;
import domain.decorator.BaconDecorator;
import domain.decorator.MushroomDecorator;
import domain.factory.PizzaType;
import domain.models.Pizza;
import domain.models.PizzaBuilder;

/**
 * Facade Pattern - Provides a simplified interface for the pizza ordering system.
 * 
 * This facade hides the complexity of:
 * - Creating pizzas using Builder and Factory patterns
 * - Adding toppings using Decorator pattern  
 * - Processing payments
 * - Arranging delivery using Adapter pattern
 * 
 * Client only needs to use simple methods like orderPizza(), addTopping(), checkout()
 */
public class PizzaOrderFacade {
    private Pizza currentPizza;
    private String customerAddress;
    private String orderId;
    private final DeliveryService deliveryService;
    private boolean isPaid;

    public PizzaOrderFacade(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
        this.orderId = generateOrderId();
        this.isPaid = false;
    }

    /**
     * Simple method to create a pizza - hides Builder and Factory complexity
     */
    public PizzaOrderFacade orderPizza(PizzaType type, double basePrice) {
        System.out.println("\n=== Starting New Order: " + orderId + " ===");
        
        PizzaBuilder builder = new PizzaBuilder();
        this.currentPizza = builder
                .type(type)
                .addIngredient("Tomato Sauce")
                .addIngredient("Mozzarella")
                .price(basePrice)
                .build();
        
        System.out.println("Created: " + currentPizza);
        return this;
    }

    /**
     * Simple method to add toppings - hides Decorator complexity
     */
    public PizzaOrderFacade addExtraCheese() {
        if (currentPizza != null) {
            currentPizza = new ExtraCheeseDecorator(currentPizza);
            System.out.println("Added extra cheese! New price: $" + String.format("%.2f", currentPizza.getPrice()));
        }
        return this;
    }

    public PizzaOrderFacade addBacon() {
        if (currentPizza != null) {
            currentPizza = new BaconDecorator(currentPizza);
            System.out.println("Added bacon! New price: $" + String.format("%.2f", currentPizza.getPrice()));
        }
        return this;
    }

    public PizzaOrderFacade addMushrooms() {
        if (currentPizza != null) {
            currentPizza = new MushroomDecorator(currentPizza);
            System.out.println("Added mushrooms! New price: $" + String.format("%.2f", currentPizza.getPrice()));
        }
        return this;
    }

    /**
     * Set delivery address
     */
    public PizzaOrderFacade deliverTo(String address) {
        this.customerAddress = address;
        System.out.println("Delivery address set: " + address);
        return this;
    }

    /**
     * Calculate total including delivery fee
     */
    public double calculateTotal() {
        if (currentPizza == null) {
            return 0;
        }
        double pizzaPrice = currentPizza.getPrice();
        double deliveryFee = deliveryService.calculateDeliveryFee(customerAddress);
        return pizzaPrice + deliveryFee;
    }

    /**
     * Simple checkout method - hides payment processing complexity
     */
    public PizzaOrderFacade processPayment(String paymentMethod) {
        double total = calculateTotal();
        System.out.println("\n--- Processing Payment ---");
        System.out.println("Pizza: $" + String.format("%.2f", currentPizza.getPrice()));
        System.out.println("Delivery Fee: $" + String.format("%.2f", 
                          deliveryService.calculateDeliveryFee(customerAddress)));
        System.out.println("Total: $" + String.format("%.2f", total));
        System.out.println("Payment method: " + paymentMethod);
        System.out.println("Payment successful!");
        this.isPaid = true;
        return this;
    }

    /**
     * Complete the order - bakes pizza and arranges delivery
     */
    public void completeOrder() {
        if (!isPaid) {
            System.out.println("Error: Please process payment first!");
            return;
        }
        
        System.out.println("\n--- Preparing Your Order ---");
        currentPizza.bake();
        
        System.out.println("\n--- Arranging Delivery ---");
        deliveryService.deliverOrder(orderId, customerAddress);
        
        System.out.println("\n=== Order " + orderId + " Complete! ===");
        System.out.println("Track your order: " + deliveryService.trackOrder(orderId));
    }

    /**
     * Get order summary
     */
    public String getOrderSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID: ").append(orderId).append("\n");
        sb.append("Pizza: ").append(currentPizza).append("\n");
        sb.append("Delivery to: ").append(customerAddress).append("\n");
        sb.append("Total: $").append(String.format("%.2f", calculateTotal()));
        return sb.toString();
    }

    public Pizza getCurrentPizza() {
        return currentPizza;
    }

    public String getOrderId() {
        return orderId;
    }

    private String generateOrderId() {
        return "ORD-" + System.currentTimeMillis() % 100000;
    }
}
