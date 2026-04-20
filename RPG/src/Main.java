import Item.Consumable.StrengthPotion;
import Item.Weapon.Weapon;
import Item.Consumable.*; // The * imports all consumables
import entity.Player;

public class Main {
    public static void main(String[] args) {
        // 1. Create the Player
        Player hero = new Player("Arthur");
        System.out.println("Starting Stats -> HP: " + hero.health + " | STR: " + hero.strength);
        System.out.println("--------------------------------------------------");

        // 2. Create the Inventory (Max capacity: 10 weight)
        Inventory backpack = new Inventory(10);

        // 3. Create some items
        Weapon sword = new Weapon("Iron Sword", 5, 15);
        Armor shield = new Armor("Wooden Shield", 4, 10);
        HealthPotion hpPotion = new HealthPotion("Minor Health Potion", 1, 20);
        StrengthPotion strPotion = new StrengthPotion("Giant's Strength Potion", 2, 5);

        // 4. Test adding items (and hitting the weight limit)
        System.out.println("--- Looting Items ---");
        backpack.addItem(sword);     // Weight is now 5/10
        backpack.addItem(shield);    // Weight is now 9/10
        backpack.addItem(hpPotion);  // Weight is now 10/10

        // This one should fail because adding 2 weight exceeds the max of 10
        backpack.addItem(strPotion);
        System.out.println("--------------------------------------------------");

        // 5. Test equipping
        System.out.println("--- Equipping Gear ---");
        backpack.equipWeapon(sword);
        System.out.println("--------------------------------------------------");

        // 6. Test using consumables and Polymorphism
        System.out.println("--- Using Items ---");

        // Let's simulate the player taking some damage first
        hero.health -= 30;
        System.out.println(hero.name + " stepped on a trap! Current HP: " + hero.health);

        // Use the potion
        backpack.useConsumable(hpPotion, hero);

        // Try to use it again (should fail because it was removed from inventory)
        backpack.useConsumable(hpPotion, hero);
        System.out.println("--------------------------------------------------");

        // 7. Verify final stats
        System.out.println("Final Stats -> HP: " + hero.health + " | STR: " + hero.strength);
    }
}