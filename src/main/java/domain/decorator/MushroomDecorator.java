package domain.decorator;

import domain.models.Pizza;

/**
 * Concrete Decorator - Adds mushroom topping to a pizza.
 */
public class MushroomDecorator extends ToppingDecorator {
    private static final double MUSHROOM_PRICE = 1.25;

    public MushroomDecorator(Pizza pizza) {
        super(pizza);
        this.price += MUSHROOM_PRICE;
        this.ingredients.add("Mushrooms");
    }

    @Override
    public String getDescription() {
        return decoratedPizza.getName() + " pizza with Mushrooms and " + ingredients;
    }

    @Override
    public void bake() {
        super.bake();
        System.out.println("Adding fresh mushrooms...");
    }
}
