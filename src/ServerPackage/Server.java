package ServerPackage;
import ClientPackage.ClientProcess;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.*;
public class Server {
    public static int c =0 ;
    public static void main(String[] args) {
        int i =0;
        try {
            ServerSocket serverSocket = new ServerSocket(1234);
            System.out.println("le serveur attend la connexion du clients");
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            while (true) {
                Socket socket = serverSocket.accept();
                i++;
                ClientProcess client = new ClientProcess(socket,i);
                client.start();
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    public int Incremante(int c){
        return c++;
    }


}