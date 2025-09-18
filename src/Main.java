public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("사용법: java Main server | client");
            return;
        }

        if ("server".equalsIgnoreCase(args[0])) {
            GameServer.main(new String[]{}); // 서버 실행
        } else if ("client".equalsIgnoreCase(args[0])) {
            GameClient.main(new String[]{}); // 클라이언트 실행
        } else {
            System.out.println("server 또는 client 입력하세요.");
        }
    }
}
