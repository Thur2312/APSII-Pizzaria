package org.yourcompany.yourproject.store;

import org.yourcompany.yourproject.factories.NYPizzaIngredientFactory;
import org.yourcompany.yourproject.pizza.*;
import org.yourcompany.yourproject.*;

public class NYPizzaStore extends PizzaStore {
    protected Pizza createPizza(String type) {
        if ("cheese".equalsIgnoreCase(type)) {
            return new CheesePizza(new NYPizzaIngredientFactory());
        } else if ("clam".equalsIgnoreCase(type)) {
            return new ClamPizza(new NYPizzaIngredientFactory());
        }
        return null;
    }
}
