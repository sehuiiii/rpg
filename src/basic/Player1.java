package basic;

public class Player1 {
    private String name1;
    private int hp;
    private int baseAttack;
    private int baseDefense;
    private Inventory1 inventory1;

    public Player1(String name) {
        this.name1 = name;
        this.hp = 100;
        this.baseAttack = 10;
        this.baseDefense = 5;
        this.inventory1 = new Inventory1();
    }

    public void takeDamage(int damage) {
        int actualDamage = Math.max(0, damage - getDefense());
        hp -= actualDamage;
        System.out.println(name1 + "은(는) " + actualDamage + "의 피해를 입었다! (남은 HP: " + hp + ")");
    }

    public void addItem(Item1 item1) {
        inventory1.addItem(item1);
    }

    public void showInventory() {
        inventory1.showItems();
    }

    public void equipItem(int index) {
        inventory1.equipItem(index);
    }

    public void showEquipped() {
        inventory1.showEquipped();
    }

    public boolean isAlive() {
        return hp > 0;
    }

    // ⚡ 장착 아이템 능력치 반영
    public int getAttack() { return baseAttack + inventory1.getAttackBonus(); }
    public int getDefense() { return baseDefense + inventory1.getDefenseBonus(); }
    public int getHp() { return hp; }
    public String getName() { return name1; }
}
