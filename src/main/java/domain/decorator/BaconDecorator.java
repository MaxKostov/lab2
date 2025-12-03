package domain.decorator;

import domain.models.Pizza;

/**
 * Concrete Decorator - Adds bacon topping to a pizza.
 */
public class BaconDecorator extends ToppingDecorator {
    private static final double BACON_PRICE = 2.00;

    public BaconDecorator(Pizza pizza) {
        super(pizza);
        this.price += BACON_PRICE;
        this.ingredients.add("Bacon");
    }

    @Override
    public String getDescription() {
        return decoratedPizza.getName() + " pizza with Bacon and " + ingredients;
    }

    @Override
    public void bake() {
        super.bake();
        System.out.println("Adding crispy bacon strips...");
    }
}
