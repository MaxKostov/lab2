package domain.decorator;

import domain.models.Pizza;

/**
 * Concrete Decorator - Adds extra cheese topping to a pizza.
 */
public class ExtraCheeseDecorator extends ToppingDecorator {
    private static final double EXTRA_CHEESE_PRICE = 1.50;

    public ExtraCheeseDecorator(Pizza pizza) {
        super(pizza);
        this.price += EXTRA_CHEESE_PRICE;
        this.ingredients.add("Extra Cheese");
    }

    @Override
    public String getDescription() {
        return decoratedPizza.getName() + " pizza with Extra Cheese and " + ingredients;
    }

    @Override
    public void bake() {
        super.bake();
        System.out.println("Adding extra cheese layer...");
    }
}
