package basic;

public class Item1 {
    private String name1;
    private int attackBoost;
    private int defenseBoost;

    public Item1(String name1, int attackBoost, int defenseBoost) {
        this.name1 = name1;
        this.attackBoost = attackBoost;
        this.defenseBoost = defenseBoost;
    }

    public String getName() { return name1; }
    public int getAttackBoost() { return attackBoost; }
    public int getDefenseBoost() { return defenseBoost; }
}
