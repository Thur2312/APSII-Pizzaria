package org.yourcompany.yourproject.store;

import org.yourcompany.yourproject.factories.ChicagoPizzaIngredientFactory;
import org.yourcompany.yourproject.pizza.CheesePizza;
import org.yourcompany.yourproject.pizza.ClamPizza;
import org.yourcompany.yourproject.pizza.Pizza;

public class ChicagoPizzaStore extends PizzaStore {
    protected Pizza createPizza(String type) {
        if ("cheese".equalsIgnoreCase(type)) {
            return new CheesePizza(new ChicagoPizzaIngredientFactory());
        } else if ("clam".equalsIgnoreCase(type)) {
            return new ClamPizza(new ChicagoPizzaIngredientFactory());
        }
        return null;
    }
}
