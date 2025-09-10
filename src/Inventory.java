import java.util.ArrayList;

public class Inventory {
    private ArrayList<Item> items;     // 보관 아이템
    private Item equippedWeapon;       // 장착 무기
    private Item equippedArmor;        // 장착 방어구

    public Inventory() {
        items = new ArrayList<>();
        equippedWeapon = null;
        equippedArmor = null;
    }

    // 아이템 추가
    public void addItem(Item item) {
        items.add(item);
        System.out.println(item.getName() + "을(를) 인벤토리에 추가했다!");
    }

    // 인벤토리 출력
    public void showItems() {
        if (items.isEmpty()) {
            System.out.println("인벤토리가 비어있다.");
            return;
        }

        System.out.println("=== 인벤토리 ===");
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            System.out.println((i+1) + ". " + item.getName()
                    + " (Atk+" + item.getAttackBoost()
                    + ", Def+" + item.getDefenseBoost() + ")");
        }
    }

    // 장착
    public void equipItem(int index) {
        if (index < 0 || index >= items.size()) {
            System.out.println("잘못된 선택입니다.");
            return;
        }

        Item item = items.get(index);

        // 무기/방어구 구분 (공격력 있으면 무기, 방어력 있으면 방어구라고 가정)
        if (item.getAttackBoost() > 0) {
            equippedWeapon = item;
            System.out.println(item.getName() + "을(를) 무기로 장착했다!");
        } else if (item.getDefenseBoost() > 0) {
            equippedArmor = item;
            System.out.println(item.getName() + "을(를) 방어구로 장착했다!");
        }
    }

    // 장착된 아이템 보기
    public void showEquipped() {
        System.out.println("=== 장착 상태 ===");
        System.out.println("무기: " + (equippedWeapon != null ? equippedWeapon.getName() : "없음"));
        System.out.println("방어구: " + (equippedArmor != null ? equippedArmor.getName() : "없음"));
    }

    // 현재 장착 아이템의 능력치 합산
    public int getAttackBonus() {
        return equippedWeapon != null ? equippedWeapon.getAttackBoost() : 0;
    }

    public int getDefenseBonus() {
        return equippedArmor != null ? equippedArmor.getDefenseBoost() : 0;
    }
}
