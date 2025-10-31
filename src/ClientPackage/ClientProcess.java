package ClientPackage;
import java.io.*;
import java.net.Socket;
import serverclientPackage.operation;
import ServerPackage.Server;

public class ClientProcess extends Thread {
    private Socket socket;
    private int i;
    public ClientProcess(Socket socket, int i) {
        this.socket = socket;
        this.i = i;
    }
    public void run() {
        try {
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            PrintWriter pw = new PrintWriter(socket.getOutputStream(),true);
            pw.println("bienvenu tu es le client numero "+i);
            System.out.println("le client " +i+" est connecté son adresse ip est "+socket.getRemoteSocketAddress());
            operation op = (operation) ois.readObject();
            synchronized (Server.class) {
                Server.c++;
                System.out.println("operation "+Server.c+"recu du client "+i);
            }
            int r=calcul(op);
            System.out.println("La resultat est = "+r);
            pw.println(r);
            System.out.println("la resultat est envoyée au client "+i);
            socket.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public static int calcul(operation m) {
        char o = m.getOperateur();
        int a = m.getA();
        int b = m.getB();
        switch (o) {
            case '*':
                return a * b;
            case '/':
                return a / b;
            case '+':
                return a + b;
            case '-':
                return a - b;
            default:
                return 0;
        }
    }
}