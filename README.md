# Creational Design Patterns

**Author:** Maxim Costov

## Objectives

- Get familiar with the Creational Design Patterns (CDPs).
- Choose a specific domain (Pizza Shop).
- Implement at least 3 CDPs for the specific domain.

## Used Design Patterns

- **Factory Method** (via `PizzaType` and `PizzaFactory`)
- **Builder** (via `PizzaBuilder`)
- **Singleton** (via `KitchenSingleton`)

## Implementation

The domain of this lab is a simple Pizza Shop. Different types of pizzas (Margherita, Pepperoni, Veggie, and also custom pizzas) are created using a combination of factory and builder patterns, with a singleton `KitchenSingleton` coordinating access to the shared `PizzaFactory` instance.

The `PizzaBuilder` provides a fluent interface to configure the pizza type, ingredients and price. Internally, it delegates the actual creation to the `PizzaFactory`, which uses the `PizzaType` strategy/factory methods to instantiate the correct concrete `Pizza` implementation. The `KitchenSingleton` ensures there is only one kitchen/factory instance in the system.

### Key Classes

- `domain.factory.PizzaFactory` – central factory responsible for creating `Pizza` instances based on a given `PizzaType` and list of ingredients.
- `domain.factory.PizzaType` – enum-like factory that defines different pizza types and encapsulates the creation logic for each of them.
- `domain.models.PizzaBuilder` – builder for assembling pizza configuration (type, ingredients, price) with a fluent API and delegating creation to the factory.
- `domain.models.KitchenSingleton` – singleton that holds a single `PizzaFactory` instance representing the shared kitchen.

## Code Snippets

### `PizzaBuilder` (Builder Pattern)

```java
public class PizzaBuilder {
    private PizzaType type;
    private final List<String> ingredients = new ArrayList<>();
    private double price;

    public PizzaBuilder type(PizzaType type) {
        this.type = type;
        return this;
    }

    public PizzaBuilder addIngredient(String ingredient) {
        this.ingredients.add(ingredient);
        return this;
    }

    public PizzaBuilder price(double price) {
        this.price = price;
        return this;
    }

    public Pizza build() {
        KitchenSingleton kitchen = KitchenSingleton.getInstance();
        PizzaFactory factory = kitchen.getPizzaFactory();
        return factory.createPizza(type, ingredients, price);
    }
}
```

### `KitchenSingleton` (Singleton Pattern)

```java
public class KitchenSingleton {
    private static KitchenSingleton instance;
    private final PizzaFactory pizzaFactory;

    private KitchenSingleton() {
        this.pizzaFactory = new PizzaFactory();
    }

    public static synchronized KitchenSingleton getInstance() {
        if (instance == null) {
            instance = new KitchenSingleton();
        }
        return instance;
    }

    public PizzaFactory getPizzaFactory() {
        return pizzaFactory;
    }
}
```

### `PizzaFactory` (Factory Method via `PizzaType`)

```java
public class PizzaFactory {

    public Pizza createPizza(PizzaType type, List<String> ingredients, double price) {
        return type.create(ingredients, price);
    }
}
```

### Usage in `Main`

```java
public static void main(String[] args) {
    Pizza margherita = new PizzaBuilder()
            .type(PizzaType.MARGHERITA)
            .addIngredient("Tomato Sauce")
            .addIngredient("Mozzarella")
            .addIngredient("Basil")
            .price(8.50)
            .build();

    margherita.bake();
}
```

## Conclusions / Results

In this lab, the Pizza Shop domain was used to explore three core Creational Design Patterns: Factory Method, Builder, and Singleton. Combining these patterns made the pizza creation logic flexible and extensible, while centralizing object creation and enforcing a single shared kitchen/factory instance.

Below is an example run of the application demonstrating pizza creation and the interaction of creational patterns together with structural patterns (Decorator, Adapter, Facade):

```text
╔════════════════════════════════════════════════════════════╗
║     PIZZA SHOP - Structural Design Patterns Demo          ║
╚════════════════════════════════════════════════════════════╝

============================================================
1. DECORATOR PATTERN - Dynamic Topping Addition
============================================================

Base pizza: Margherita pizza with [Tomato Sauce, Mozzarella, Basil] — $8,50
Baking a classic Margherita...

After adding extra cheese: Margherita pizza with Extra Cheese and [Tomato Sauce, Mozzarella, Basil, Extra Cheese] — $10,00
After adding bacon: Margherita pizza with Bacon and [Tomato Sauce, Mozzarella, Basil, Extra Cheese, Bacon] — $12,00
After adding mushrooms: Margherita pizza with Mushrooms and [Tomato Sauce, Mozzarella, Basil, Extra Cheese, Bacon, Mushrooms] — $13,25

Baking the fully decorated pizza:
Baking a classic Margherita...
Adding extra cheese layer...
Adding crispy bacon strips...
Adding fresh mushrooms...

============================================================
2. ADAPTER PATTERN - External Delivery Service Integration
============================================================

--- Using Internal Delivery Service ---
[Internal Delivery] Dispatching order 001 to 123 Main St, 12345
[Internal Delivery] Our driver is on the way!
Delivery fee: $2.5
Tracking: Order 001 is being delivered by our team!

--- Using External Delivery API via Adapter ---
[Adapter] Converting delivery request for order: 002
[External API] Shipping item PIZZA-002 to 456 Oak Ave, 67890 with priority: STANDARD
Delivery fee: $4,10
Tracking: Your order is on the way!

============================================================
3. FACADE PATTERN - Simplified Pizza Ordering
============================================================

=== Starting New Order: ORD-4313 ===
Created: Pepperoni pizza with [Tomato Sauce, Mozzarella] — $9,50
Added extra cheese! New price: $11,00
Added bacon! New price: $13,00
Delivery address set: 789 Pizza Lane, 54321

--- Processing Payment ---
Pizza: $13,00
Delivery Fee: $4,60
Total: $17,60
Payment method: Credit Card
Payment successful!

--- Preparing Your Order ---
Baking a spicy Pepperoni...
Adding extra cheese layer...
Adding crispy bacon strips...

--- Arranging Delivery ---
[Adapter] Converting delivery request for order: ORD-4313
[External API] Shipping item PIZZA-ORD-4313 to 789 Pizza Lane, 54321 with priority: STANDARD

=== Order ORD-4313 Complete! ===
Track your order: Your order is on the way!

--- Another Order (Internal Delivery) ---

=== Starting New Order: ORD-4316 ===
Created: Veggie pizza with [Tomato Sauce, Mozzarella] — $8,00
Added mushrooms! New price: $9,25
Added extra cheese! New price: $10,75
Delivery address set: 321 Health St, 11111

--- Processing Payment ---
Pizza: $10,75
Delivery Fee: $2,50
Total: $13,25
Payment method: Cash
Payment successful!

--- Preparing Your Order ---
Baking a healthy Veggie pizza...
Adding fresh mushrooms...
Adding extra cheese layer...

--- Arranging Delivery ---
[Internal Delivery] Dispatching order ORD-4316 to 321 Health St, 11111
[Internal Delivery] Our driver is on the way!

=== Order ORD-4316 Complete! ===
Track your order: Order ORD-4316 is being delivered by our team!

============================================================
STRUCTURAL PATTERNS SUMMARY
============================================================
✓ Decorator: Added toppings dynamically without modifying pizza classes
✓ Adapter: Integrated external API with incompatible interface
✓ Facade: Simplified complex ordering process with fluent interface
```

This output demonstrates how creational patterns (Factory Method, Builder, Singleton) work together with structural patterns to build and deliver pizzas in a flexible and maintainable way.