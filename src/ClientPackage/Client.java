package ClientPackage;
import serverclientPackage.operation;

import java.io.*;
import java.util.Scanner;
import java.io.IOException;
import java.net.*;
public class Client extends Thread {

    public static void main(String[] args) throws UnknownHostException, IOException {
        try {
            Socket socket = new Socket("localhost", 1234);
            System.out.println("connecté au serveur");
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            Scanner scanner = new Scanner(System.in);
            System.out.println(br.readLine());
            System.out.print("entrez le premier nombre");
            int a = scanner.nextInt();
            System.out.print("entrez l'opérateur");
            char op = scanner.next().charAt(0);
            System.out.print("entrez le deuxieme nombre");
            int b = scanner.nextInt();
            operation oper = new operation(a,b,op);
            oos.writeObject(oper);
            System.out.println("votre operation est envoye");
            String r = br.readLine();
            System.out.println("la resultat est = " + r);
            socket.close();
            System.out.println("déconnecté du serveur");

        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}