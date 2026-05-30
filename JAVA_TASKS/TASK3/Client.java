import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args)
            throws IOException {

        Socket socket =
                new Socket("localhost", 1234);

        System.out.println("Connected To Server");

        DataInputStream dis =
                new DataInputStream(socket.getInputStream());

        DataOutputStream dos =
                new DataOutputStream(socket.getOutputStream());

        Scanner sc = new Scanner(System.in);

        Thread sendMessage = new Thread(() -> {

            while (true) {

                try {

                    String msg = sc.nextLine();

                    dos.writeUTF(msg);

                } catch (Exception e) {
                    break;
                }
            }
        });

        Thread readMessage = new Thread(() -> {

            while (true) {

                try {

                    String msg = dis.readUTF();

                    System.out.println("Received: " + msg);

                } catch (Exception e) {
                    break;
                }
            }
        });

        sendMessage.start();
        readMessage.start();
    }
}