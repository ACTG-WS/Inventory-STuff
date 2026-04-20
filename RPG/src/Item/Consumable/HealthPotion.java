package Item.Consumable;

import Item.Item;
import entity.Player; // <--- Add this line!

public class HealthPotion extends Consumable {
    private int healAmount;

    public HealthPotion(String name, int weight, int healAmount) {
        super(name, weight);
        this.healAmount = healAmount;
    }

    @Override
    public void use(Player target) {
        target.health += healAmount;
        System.out.println(target.name + " heals for " + healAmount + " HP!");
    }
}
