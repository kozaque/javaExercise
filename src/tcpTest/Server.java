package tcpTest;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private ServerSocket sc;
    private Socket clientSocket;
    private BufferedReader br;
    private PrintWriter out;

    public void run(int port){

        try{
            sc = new ServerSocket(port);
            System.out.println("server is working! ");

            while(true){
                clientSocket = sc.accept();
                System.out.println("CLIENT CONNECTED! ");

                br = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream())
                );

                out = new PrintWriter(clientSocket.getOutputStream(), true);
                String message;
                while((message = br.readLine()) != null && !message.equals("exit()")){
                    System.out.println("recieved message: " + message);

                    if(message.equals("chat gpt")){
                        out.println("Nah bro, get out!");
                    } else {
                        out.println("Message received!");
                    }
                }
                System.out.println("client disconnected! ");
                clientSocket.close();
                br.close();
                out.close();
                break;
            }


        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
