package Item.Consumable;

import entity.Player;

public class MaxHealthElixir extends Consumable {
    public MaxHealthElixir() {
        super("Max Health Elixir", 1);
    }

    @Override
    public void use(Player target) {
        target.health += 100; // A massive boost
        System.out.println(target.name + " drank a legendary elixir! HP is now " + target.health);
    }
}
