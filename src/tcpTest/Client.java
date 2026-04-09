package tcpTest;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader br;

    public void StartConnection(String ip, int port){
        try {
            clientSocket = new Socket(ip, port);
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        }catch(IOException e){e.printStackTrace();}
    }
    public String sendMsg(String msg) throws IOException{
        out.println(msg);
        String responce = br.readLine();
        return responce;

    }
    public void stoppp() throws IOException {
        br.close();
        out.close();
        clientSocket.close();
    }


}
