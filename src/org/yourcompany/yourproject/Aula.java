package org.yourcompany.yourproject;

import org.yourcompany.yourproject.store.ChicagoPizzaStore;
import org.yourcompany.yourproject.store.NYPizzaStore;
import org.yourcompany.yourproject.store.PizzaStore;

public class Aula {
    public static void main(String[] args) {
        PizzaStore ny = new NYPizzaStore();
        PizzaStore chicago = new ChicagoPizzaStore();

        System.out.println("Ordering a NY cheese pizza:");
        var p1 = ny.orderPizza("cheese");
        System.out.println(p1);

        System.out.println("Ordering a Chicago clam pizza:");
        var p2 = chicago.orderPizza("clam");
        System.out.println(p2);
    }
}
