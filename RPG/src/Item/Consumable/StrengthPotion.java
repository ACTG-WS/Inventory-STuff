package Item.Consumable;

import entity.Player;

public class StrengthPotion extends Consumable {
    private int strengthBoost;

    public StrengthPotion(String name, int weight, int strengthBoost) {
        super(name, weight);
        this.strengthBoost = strengthBoost;
    }

    @Override
    public void use(Player target) {
        target.strength += strengthBoost;
        System.out.println(target.name + " feels a surge of power! Strength +" + strengthBoost);
    }


}
