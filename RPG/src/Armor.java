import Item.Item;

public class Armor extends Item {
    private int defense;

    public Armor(String name, int weight, int defense) {
        super(name, weight);
        this.defense = defense;
    }

    public int getDefense() { return defense; }
}
