import java.io.*;
import java.net.*;
import java.util.*;

public class Server {

    private static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(1234);

        System.out.println("Server Started...");
        System.out.println("Waiting for clients...");

        while (true) {

            Socket socket = serverSocket.accept();

            System.out.println("New Client Connected");

            DataInputStream dis =
                    new DataInputStream(socket.getInputStream());

            DataOutputStream dos =
                    new DataOutputStream(socket.getOutputStream());

            ClientHandler client =
                    new ClientHandler(socket, dis, dos);

            Thread thread = new Thread(client);

            clients.add(client);

            thread.start();
        }
    }

    static class ClientHandler implements Runnable {

        private Socket socket;
        private DataInputStream dis;
        private DataOutputStream dos;

        public ClientHandler(Socket socket,
                             DataInputStream dis,
                             DataOutputStream dos) {

            this.socket = socket;
            this.dis = dis;
            this.dos = dos;
        }

        @Override
        public void run() {

            String received;

            while (true) {

                try {

                    received = dis.readUTF();

                    if (received.equalsIgnoreCase("exit")) {

                        socket.close();
                        break;
                    }

                    System.out.println("Message: " + received);

                    for (ClientHandler client : clients) {

                        if (client != this) {

                            client.dos.writeUTF(received);
                        }
                    }

                } catch (Exception e) {
                    break;
                }
            }

            try {
                dis.close();
                dos.close();
            } catch (Exception e) {
            }
        }
    }
}