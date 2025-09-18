import java.util.*;

public class Inventory {
    private List<Item> items = new ArrayList<>();
    private Item equippedWeapon = null;
    private Item equippedArmor = null;

    public void addItem(Item it) { items.add(it); }
    public List<Item> getItems() { return Collections.unmodifiableList(items); }

    // 장착: 인덱스(0-based)
    public boolean equipItem(int idx) {
        if (idx < 0 || idx >= items.size()) return false;
        Item it = items.get(idx);
        if (it.getAttackBoost() > 0) {
            equippedWeapon = it;
            return true;
        } else if (it.getDefenseBoost() > 0) {
            equippedArmor = it;
            return true;
        }
        return false;
    }

    public int getAttackBonus() { return equippedWeapon != null ? equippedWeapon.getAttackBoost() : 0; }
    public int getDefenseBonus() { return equippedArmor != null ? equippedArmor.getDefenseBoost() : 0; }

    public String getEquippedWeaponName() { return equippedWeapon != null ? equippedWeapon.getName() : "없음"; }
    public String getEquippedArmorName() { return equippedArmor != null ? equippedArmor.getName() : "없음"; }
}
