import java.util.function.Consumer;

public class Battle {
    private Player player;
    private Monster monster;
    private boolean active = true;
    private Consumer<String> selfSend;   // 결과를 플레이어에게
    private Consumer<String> globalSend; // 브로드캐스트

    public Battle(Player p, Monster m, Consumer<String> selfSend, Consumer<String> globalSend) {
        this.player = p;
        this.monster = m;
        this.selfSend = selfSend;
        this.globalSend = globalSend;
        selfSend.accept("전투 시작! 몬스터: " + m.getName());
    }

    public boolean isActive() { return active; }

    // 플레이어가 공격
    public void playerAttack() {
        if (!active) { selfSend.accept("전투가 끝났습니다."); return; }
        int pAtk = player.attackValue();
        monster.takeDamage(pAtk);
        selfSend.accept(player.getName() + "가 " + monster.getName() + "에게 " + pAtk + "의 피해를 줌. (몬스터 HP:" + Math.max(0, monster.getHp()) + ")");
        if (!monster.isAlive()) {
            selfSend.accept("몬스터 처치! 보상 획득.");
            player.addExp(monster.getExpReward());
            // 보상: 랜덤 아이템
            Item reward = Utils.randomReward();
            player.addItem(reward);
            globalSend.accept("[전리품] " + player.getName() + "님이 " + monster.getName() + " 처치 후 " + reward.getName() + " 획득!");
            active = false;
            return;
        }
        // 몬스터 반격
        int mAtk = monster.getAttack();
        player.takeDamage(mAtk);
        selfSend.accept(monster.getName() + "가 반격하여 " + mAtk + "의 데미지를 입힘. (플레이어 HP:" + Math.max(0, player.getHp()) + ")");
        if (!player.isAlive()) {
            selfSend.accept("당신은 쓰러졌다...");
            globalSend.accept("[사망] " + player.getName() + "님이 전투에서 사망했습니다.");
            active = false;
        }
    }
}
