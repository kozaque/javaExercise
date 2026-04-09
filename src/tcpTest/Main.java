package tcpTest;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        new Thread(() -> {
            Server serve = new Server();
            serve.run(8080);
        }).start();

        try { Thread.sleep(500); } catch (InterruptedException e) {}

        try {
            Client cli = new Client();
            cli.StartConnection("127.0.0.1", 8080);
            System.out.println(cli.sendMsg("Make coding great again"));
            System.out.println(cli.sendMsg("chat gpt"));
            cli.stoppp();
        } catch (IOException e) {
            System.out.println("Fahh!");
        }
    }
}
