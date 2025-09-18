public class Item {
    private String name;
    private int attackBoost;
    private int defenseBoost;

    public Item(String name, int a, int d) { this.name = name; this.attackBoost = a; this.defenseBoost = d; }
    public String getName() { return name; }
    public int getAttackBoost() { return attackBoost; }
    public int getDefenseBoost() { return defenseBoost; }
}
