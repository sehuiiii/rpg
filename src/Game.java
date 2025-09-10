import java.util.Scanner;

public class Game {
    private Player player;
    private Scanner sc = new Scanner(System.in);

    public void start() {
        System.out.print("플레이어 이름 입력: ");
        String name = sc.nextLine();
        player = new Player(name);
        System.out.println(name + "의 모험이 시작된다!");

        Monster monster = new Monster("슬라임", 30, 5);
        battle(monster);
    }

    private void battle(Monster monster) {
        System.out.println(monster.getName() + "이(가) 나타났다!");

        while (player.isAlive() && monster.isAlive()) {
            System.out.println("\n[1] 공격 [2] 도망");
            int choice = sc.nextInt();

            if (choice == 1) {
                monster.takeDamage(player.getAttack());
                if (monster.isAlive()) {
                    player.takeDamage(monster.getAttack());
                }
            } else {
                System.out.println("도망쳤다!");
                return;
            }
        }

        if (player.isAlive()) {
            System.out.println("승리했다!");
            player.addItem(new Item("초급 검", 5, 0));
        } else {
            System.out.println("패배했다...");
        }
    }
}
