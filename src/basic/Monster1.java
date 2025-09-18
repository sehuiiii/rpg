package basic;

public class Monster1 {
    private String name1;
    private int hp;
    private int attack;

    public Monster1(String name1, int hp, int attack) {
        this.name1 = name1;
        this.hp = hp;
        this.attack = attack;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        System.out.println(name1 + "은(는) " + damage + "의 피해를 입었다! (남은 HP: " + hp + ")");
    }

    public boolean isAlive() {
        return hp > 0;
    }

    // getter
    public int getAttack() { return attack; }
    public int getHp() { return hp; }
    public String getName() { return name1; }
}
