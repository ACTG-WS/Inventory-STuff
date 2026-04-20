import Item.Consumable.Consumable;
import Item.Item;
import Item.Weapon.Weapon;
import entity.Player;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Item> items;
    private int maxCapacity;
    private int currentWeight;

    // Equipment slots
    private Weapon equippedWeapon;
    private Armor equippedArmor;

    public Inventory(int maxCapacity) {
        this.items = new ArrayList<>();
        this.maxCapacity = maxCapacity;
        this.currentWeight = 0;
    }

    public boolean addItem(Item item) {
        if (currentWeight + item.getWeight() > maxCapacity) {
            System.out.println("Inventory full! Cannot carry " + item.getName());
            return false;
        }
        items.add(item);
        currentWeight += item.getWeight();
        System.out.println("Added " + item.getName() + " to inventory.");
        return true;
    }

    public void removeItem(Item item) {
        if (items.remove(item)) {
            currentWeight -= item.getWeight();
            System.out.println("Dropped " + item.getName());
        }
    }

    public void equipWeapon(Weapon weapon) {
        if (items.contains(weapon)) {
            this.equippedWeapon = weapon;
            System.out.println("Equipped weapon: " + weapon.getName());
        } else {
            System.out.println("You don't have that weapon in your inventory.");
        }
    }

    public void useConsumable(Consumable consumable, Player target) {
        if (items.contains(consumable)) {
            consumable.use(target);
            removeItem(consumable); // Potions are consumed upon use
        } else {
            System.out.println("You don't have that item.");
        }
    }
    public void showItems() {
        if (items.isEmpty()) {
            System.out.println("Your inventory is empty.");
        } else {
            System.out.println("Items in Bag (" + currentWeight + "/" + maxCapacity + " lbs):");
            for (Item i : items) {
                System.out.println("- " + i.getName() + " (" + i.getWeight() + " lbs)");
            }
        }
    }
}