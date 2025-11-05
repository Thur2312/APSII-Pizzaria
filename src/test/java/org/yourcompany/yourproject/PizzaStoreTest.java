package org.yourcompany.yourproject;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.yourcompany.yourproject.store.*;

public class PizzaStoreTest {
    @Test
    public void testOrderCheesePizzaFromNY() {
        PizzaStore store = new NYPizzaStore();
        var pizza = store.orderPizza("cheese");
        assertNotNull(pizza);
        assertTrue(pizza.getName().toLowerCase().contains("cheese"));
    }
}
