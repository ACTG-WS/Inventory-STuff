package Item.Consumable; // 1. Package at the top

import Item.Item;        // 2. Import the parent
import entity.Player;    // 3. Import the Player

public abstract class Consumable extends Item { // Opening bracket for the class

    public Consumable(String name, int weight) { // Opening bracket for constructor
        super(name, weight);
    } // Closing bracket for constructor

    // This is the method subclasses must implement
    public abstract void use(Player target);

} // <--- THIS IS LIKELY THE ONE YOU ARE MISSING!

