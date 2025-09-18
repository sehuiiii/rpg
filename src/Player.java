import java.util.*;

public class Player {
    private String name;
    private int hp;
    private int baseAttack;
    private int baseDefense;
    private int level;
    private int exp;
    private Inventory inventory;

    public Player(String name) {
        this.name = name;
        this.hp = 120;
        this.baseAttack = 12;
        this.baseDefense = 6;
        this.level = 1;
        this.exp = 0;
        this.inventory = new Inventory();
        // 시작 아이템
        inventory.addItem(new Item("초보자의 검", 3, 0));
    }

    public String getName() { return name; }
    public boolean isAlive() { return hp > 0; }
    public void heal(int amount) { hp += amount; }

    public void takeDamage(int dmg) {
        int d = Math.max(0, dmg - getDefense());
        hp -= d;
    }

    public int attackValue() { return baseAttack + inventory.getAttackBonus(); }
    public int getDefense() { return baseDefense + inventory.getDefenseBonus(); }
    public int getHp() { return hp; }

    public void addExp(int e) {
        exp += e;
        while (exp >= needExp()) {
            exp -= needExp();
            levelUp();
        }
    }

    private int needExp() { return level * 20; }
    private void levelUp() {
        level++;
        baseAttack += 3;
        baseDefense += 2;
        hp += 20;
    }

    public void addItem(Item it) { inventory.addItem(it); }

    public List<String> showInventoryLines() {
        List<String> lines = new ArrayList<>();
        lines.add("=== 인벤토리 ===");
        List<Item> items = inventory.getItems();
        if (items.isEmpty()) lines.add("비어있음");
        for (int i = 0; i < items.size(); i++) {
            Item it = items.get(i);
            lines.add((i+1) + ". " + it.getName() + " (Atk+" + it.getAttackBoost() + ", Def+" + it.getDefenseBoost() + ")");
        }
        lines.add("장착 - 무기: " + (inventory.getEquippedWeaponName()) + ", 방어구: " + (inventory.getEquippedArmorName()));
        return lines;
    }

    public boolean equipByIndex(int idx) { return inventory.equipItem(idx); }

    public String statsLine() {
        return String.format("Lv%d %s HP:%d Atk:%d Def:%d Exp:%d/%d", level, name, hp, attackValue(), getDefense(), exp, needExp());
    }
}
