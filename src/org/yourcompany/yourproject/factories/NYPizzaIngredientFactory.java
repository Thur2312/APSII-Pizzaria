package org.yourcompany.yourproject.factories;

import org.yourcompany.yourproject.*;
import org.yourcompany.yourproject.ingredients.*;

public class NYPizzaIngredientFactory implements PizzaIngredientFactory {
    public Dough createDough() { return new ThinCrustDough(); }
    public Sauce createSauce() { return new MarinaraSauce(); }
    public Cheese createCheese() { return new ReggianoCheese(); }
    public Veggies[] createVeggies() { return new Veggies[] { new Garlic(), new Onion(), new Mushroom() }; }
    public Pepperoni createPepperoni() { return new SlicedPepperoni(); }
    public Clam createClam() { return new FreshClams(); }
}
