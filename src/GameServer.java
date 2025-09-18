import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class GameServer {
    private static final int PORT = 12345;
    private static ExecutorService pool = Executors.newCachedThreadPool();
    private static List<ClientHandler> clients = Collections.synchronizedList(new ArrayList<>());
    // 플레이어 이름 -> Player 객체
    private static ConcurrentHashMap<String, Player> players = new ConcurrentHashMap<>();

    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(PORT);
        System.out.println("서버 시작: 포트 " + PORT);

        while (true) {
            Socket socket = server.accept();
            ClientHandler handler = new ClientHandler(socket);
            clients.add(handler);
            pool.execute(handler);
        }
    }

    static void broadcast(String msg) {
        synchronized (clients) {
            for (ClientHandler c : clients) {
                c.send(msg);
            }
        }
    }

    static class ClientHandler implements Runnable {
        private Socket socket;
        private BufferedReader in;
        private PrintWriter out;
        private Player player;
        private Monster currentMonster;
        private Battle ongoingBattle;

        ClientHandler(Socket socket) throws IOException {
            this.socket = socket;
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new PrintWriter(socket.getOutputStream(), true);
            send("환영합니다! 먼저 로그인하세요: LOGIN <이름>");
        }

        void send(String s) { out.println(s); }

        @Override
        public void run() {
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    handle(line.trim());
                }
            } catch (IOException e) {
                // connection closed
            } finally {
                try { socket.close(); } catch (IOException ignored) {}
                clients.remove(this);
                if (player != null) {
                    players.remove(player.getName());
                    broadcast("[서버] " + player.getName() + "님이 접속을 종료했습니다.");
                }
            }
        }

        private void handle(String cmd) {
            try {
                if (cmd.startsWith("LOGIN ")) {
                    String name = cmd.substring(6).trim();
                    if (name.isEmpty()) { send("이름을 입력하세요."); return; }
                    if (players.containsKey(name)) { send("이미 같은 이름의 플레이어가 있습니다."); return; }
                    player = new Player(name);
                    players.put(name, player);
                    send("로그인 완료. 사용 가능한 명령: SPAWN / ATTACK / RUN / INVENTORY / EQUIP <idx> / STATS");
                    broadcast("[서버] " + name + "님이 입장했습니다.");
                    return;
                }

                if (player == null) { send("먼저 LOGIN 하세요."); return; }

                if (cmd.equalsIgnoreCase("SPAWN")) {
                    currentMonster = Utils.randomMonster();
                    send("몬스터 등장: " + currentMonster.getName() + " (HP:" + currentMonster.getHp() + ", Atk:" + currentMonster.getAttack() + ")");
                    ongoingBattle = new Battle(player, currentMonster, (s) -> send(s), (s) -> broadcast(s));
                    return;
                }

                if (cmd.equalsIgnoreCase("ATTACK")) {
                    if (ongoingBattle == null) { send("싸울 몬스터가 없습니다. SPAWN으로 몬스터를 소환하세요."); return; }
                    ongoingBattle.playerAttack();
                    if (!ongoingBattle.isActive()) {
                        ongoingBattle = null;
                        currentMonster = null;
                    }
                    return;
                }

                if (cmd.equalsIgnoreCase("RUN")) {
                    if (ongoingBattle != null) {
                        send("도망쳤다!");
                        ongoingBattle = null;
                        currentMonster = null;
                    } else send("도망칠 몬스터가 없습니다.");
                    return;
                }

                if (cmd.equalsIgnoreCase("INVENTORY")) {
                    player.showInventoryLines().forEach(this::send);
                    return;
                }

                if (cmd.startsWith("EQUIP ")) {
                    try {
                        int idx = Integer.parseInt(cmd.split("\\s+")[1]) - 1;
                        boolean ok = player.equipByIndex(idx);
                        send(ok ? "장착 완료." : "장착 실패. 인덱스를 확인하세요.");
                    } catch (Exception e) { send("사용법: EQUIP <인벤토리 번호>"); }
                    return;
                }

                if (cmd.equalsIgnoreCase("STATS")) {
                    send(player.statsLine());
                    return;
                }

                send("알 수 없는 명령: " + cmd);
            } catch (Exception e) {
                send("명령 처리 중 오류: " + e.getMessage());
            }
        }
    }
}
