package client;

import domain.adapter.DeliveryService;
import domain.adapter.ExternalDeliveryAPI;
import domain.adapter.ExternalDeliveryAdapter;
import domain.adapter.InternalDeliveryService;
import domain.decorator.BaconDecorator;
import domain.decorator.ExtraCheeseDecorator;
import domain.decorator.MushroomDecorator;
import domain.facade.PizzaOrderFacade;
import domain.factory.PizzaType;
import domain.models.Pizza;
import domain.models.PizzaBuilder;

/**
 * Main client demonstrating Structural Design Patterns:
 * 1. Decorator Pattern - Adding toppings dynamically to pizzas
 * 2. Adapter Pattern - Integrating external delivery service
 * 3. Facade Pattern - Simplifying the pizza ordering process
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     PIZZA SHOP - Structural Design Patterns Demo          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
        // ============================================================
        // DECORATOR PATTERN DEMONSTRATION
        // ============================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("1. DECORATOR PATTERN - Dynamic Topping Addition");
        System.out.println("=".repeat(60));
        
        // Create a basic Margherita pizza
        Pizza margherita = new PizzaBuilder()
                .type(PizzaType.MARGHERITA)
                .addIngredient("Tomato Sauce")
                .addIngredient("Mozzarella")
                .addIngredient("Basil")
                .price(8.50)
                .build();
        
        System.out.println("\nBase pizza: " + margherita);
        margherita.bake();
        
        // Decorate with extra cheese
        Pizza withCheese = new ExtraCheeseDecorator(margherita);
        System.out.println("\nAfter adding extra cheese: " + withCheese);
        
        // Decorate with bacon (stacking decorators)
        Pizza withCheeseAndBacon = new BaconDecorator(withCheese);
        System.out.println("After adding bacon: " + withCheeseAndBacon);
        
        // Decorate with mushrooms (triple decoration)
        Pizza fullyLoaded = new MushroomDecorator(withCheeseAndBacon);
        System.out.println("After adding mushrooms: " + fullyLoaded);
        
        System.out.println("\nBaking the fully decorated pizza:");
        fullyLoaded.bake();
        
        // ============================================================
        // ADAPTER PATTERN DEMONSTRATION
        // ============================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("2. ADAPTER PATTERN - External Delivery Service Integration");
        System.out.println("=".repeat(60));
        
        // Using internal delivery service (implements our interface directly)
        System.out.println("\n--- Using Internal Delivery Service ---");
        DeliveryService internalDelivery = new InternalDeliveryService();
        internalDelivery.deliverOrder("001", "123 Main St, 12345");
        System.out.println("Delivery fee: $" + internalDelivery.calculateDeliveryFee("123 Main St, 12345"));
        System.out.println("Tracking: " + internalDelivery.trackOrder("001"));
        
        // Using external delivery service via adapter
        System.out.println("\n--- Using External Delivery API via Adapter ---");
        ExternalDeliveryAPI externalAPI = new ExternalDeliveryAPI();
        DeliveryService externalDelivery = new ExternalDeliveryAdapter(externalAPI);
        
        externalDelivery.deliverOrder("002", "456 Oak Ave, 67890");
        System.out.println("Delivery fee: $" + String.format("%.2f", 
                          externalDelivery.calculateDeliveryFee("456 Oak Ave, 67890")));
        System.out.println("Tracking: " + externalDelivery.trackOrder("002"));
        
        // ============================================================
        // FACADE PATTERN DEMONSTRATION
        // ============================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("3. FACADE PATTERN - Simplified Pizza Ordering");
        System.out.println("=".repeat(60));
        
        // Create facade with external delivery adapter
        PizzaOrderFacade orderFacade = new PizzaOrderFacade(externalDelivery);
        
        // Simple fluent interface to order a pizza with toppings
        orderFacade
            .orderPizza(PizzaType.PEPPERONI, 9.50)
            .addExtraCheese()
            .addBacon()
            .deliverTo("789 Pizza Lane, 54321")
            .processPayment("Credit Card")
            .completeOrder();
        
        // Another order using internal delivery
        System.out.println("\n--- Another Order (Internal Delivery) ---");
        PizzaOrderFacade orderFacade2 = new PizzaOrderFacade(internalDelivery);
        
        orderFacade2
            .orderPizza(PizzaType.VEGGIE, 8.00)
            .addMushrooms()
            .addExtraCheese()
            .deliverTo("321 Health St, 11111")
            .processPayment("Cash")
            .completeOrder();
        
        // ============================================================
        // SUMMARY
        // ============================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("STRUCTURAL PATTERNS SUMMARY");
        System.out.println("=".repeat(60));
        System.out.println("✓ Decorator: Added toppings dynamically without modifying pizza classes");
        System.out.println("✓ Adapter: Integrated external API with incompatible interface");
        System.out.println("✓ Facade: Simplified complex ordering process with fluent interface");
    }
}
