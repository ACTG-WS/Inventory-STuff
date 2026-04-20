package Item.Weapon;

import Item.Item; // Must import the parent!

public class Weapon extends Item {
    private int damage;

    public Weapon(String name, int weight, int damage) {
        super(name, weight);
        this.damage = damage;
    }
}
