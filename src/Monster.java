public class Monster {
    private String name;
    private int hp;
    private int attack;
    private int expReward;

    public Monster(String name, int hp, int atk, int expReward) {
        this.name = name; this.hp = hp; this.attack = atk; this.expReward = expReward;
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getAttack() { return attack; }
    public int getExpReward() { return expReward; }

    public void takeDamage(int d) { hp -= d; }
    public boolean isAlive() { return hp > 0; }
}
