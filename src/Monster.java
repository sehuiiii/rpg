public class Monster {
    private String name;
    private int hp;
    private int attack;

    public Monster(String name, int hp, int attack) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        System.out.println(name + "은(는) " + damage + "의 피해를 입었다! (남은 HP: " + hp + ")");
    }

    public boolean isAlive() {
        return hp > 0;
    }

    // getter
    public int getAttack() { return attack; }
    public int getHp() { return hp; }
    public String getName() { return name; }
}
