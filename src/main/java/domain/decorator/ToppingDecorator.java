package domain.decorator;

import domain.models.Pizza;

import java.util.ArrayList;
import java.util.List;

/**
 * Decorator Pattern - Abstract decorator for Pizza toppings.
 * Allows adding extra toppings to any pizza dynamically.
 */
public abstract class ToppingDecorator extends Pizza {
    protected Pizza decoratedPizza;

    public ToppingDecorator(Pizza pizza) {
        super(pizza.getName(), new ArrayList<>(pizza.getIngredients()), pizza.getPrice());
        this.decoratedPizza = pizza;
    }

    public abstract String getDescription();

    @Override
    public void bake() {
        decoratedPizza.bake();
    }

    @Override
    public String toString() {
        return getDescription() + " — $" + String.format("%.2f", price);
    }
}
