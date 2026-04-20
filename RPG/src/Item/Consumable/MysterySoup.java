package Item.Consumable;

import entity.Player;

public class MysterySoup extends Consumable {
    public MysterySoup() {
        super("Mystery Soup", 2);
    }

    @Override
    public void use(Player target) {
        // Adds a bit of randomness!
        int effect = (int)(Math.random() * 20) - 10; // Random number between -10 and 10
        target.health += effect;

        if (effect > 0) {
            System.out.println("The soup was delicious! +" + effect + " HP");
        } else {
            System.out.println("The soup tasted like feet... " + effect + " HP");
        }
    }



}
