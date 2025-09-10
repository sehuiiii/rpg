public class Player {
    private String name;
    private int hp;
    private int baseAttack;
    private int baseDefense;
    private Inventory inventory;

    public Player(String name) {
        this.name = name;
        this.hp = 100;
        this.baseAttack = 10;
        this.baseDefense = 5;
        this.inventory = new Inventory();
    }

    public void takeDamage(int damage) {
        int actualDamage = Math.max(0, damage - getDefense());
        hp -= actualDamage;
        System.out.println(name + "은(는) " + actualDamage + "의 피해를 입었다! (남은 HP: " + hp + ")");
    }

    public void addItem(Item item) {
        inventory.addItem(item);
    }

    public void showInventory() {
        inventory.showItems();
    }

    public void equipItem(int index) {
        inventory.equipItem(index);
    }

    public void showEquipped() {
        inventory.showEquipped();
    }

    public boolean isAlive() {
        return hp > 0;
    }

    // ⚡ 장착 아이템 능력치 반영
    public int getAttack() { return baseAttack + inventory.getAttackBonus(); }
    public int getDefense() { return baseDefense + inventory.getDefenseBonus(); }
    public int getHp() { return hp; }
    public String getName() { return name; }
}
