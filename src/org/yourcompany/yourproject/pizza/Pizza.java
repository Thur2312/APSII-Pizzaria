package org.yourcompany.yourproject.pizza;

import org.yourcompany.yourproject.Cheese;
import org.yourcompany.yourproject.Clam;
import org.yourcompany.yourproject.Dough;
import org.yourcompany.yourproject.Pepperoni;
import org.yourcompany.yourproject.Sauce;
import org.yourcompany.yourproject.Veggies;

public abstract class Pizza {
    protected String name;
    protected Dough dough;
    protected Sauce sauce;
    protected Veggies[] veggies;
    protected Cheese cheese;
    protected Pepperoni pepperoni;
    protected Clam clam;

    public abstract void prepare();

    public void bake() { System.out.println("Baking " + name); }
    public void cut() { System.out.println("Cutting " + name); }
    public void box() { System.out.println("Boxing " + name); }
    public String getName() { return name; }
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("---- " + name + " ----\n");
        if (dough != null) sb.append(dough + "\n");
        if (sauce != null) sb.append(sauce + "\n");
        if (cheese != null) sb.append(cheese + "\n");
        if (pepperoni != null) sb.append(pepperoni + "\n");
        if (clam != null) sb.append(clam + "\n");
        if (veggies != null) {
            for (Veggies v : veggies) sb.append(v + ", ");
            sb.append("\n");
        }
        return sb.toString();
    }
}
