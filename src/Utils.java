import java.util.*;

public class Utils {
    private static Random rand = new Random();

    public static Monster randomMonster() {
        int pick = rand.nextInt(4);
        switch (pick) {
            case 0: return new Monster("슬라임", 30, 5, 10);
            case 1: return new Monster("고블린", 60, 10, 18);
            case 2: return new Monster("스켈레톤", 80, 12, 25);
            default: return new Monster("드래곤주니어", 150, 18, 60);
        }
    }

    public static Item randomReward() {
        int p = rand.nextInt(100);
        if (p < 60) return new Item("포션", 0, 0);
        if (p < 85) return new Item("단검", 4, 0);
        if (p < 98) return new Item("가죽갑옷", 0, 3);
        return new Item("용의 검", 12, 5);
    }
}
