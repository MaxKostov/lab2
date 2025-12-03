package domain.models;

import java.util.List;

public abstract class Pizza {
    protected String name;
    protected List<String> ingredients;
    protected double price;

    public Pizza(String name, List<String> ingredients, double price) {
        this.name = name;
        this.ingredients = ingredients;
        this.price = price;
    }

    public abstract void bake();

    public String getName() {
        return name;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " pizza with " + ingredients + " — $" + String.format("%.2f", price);
    }
}
