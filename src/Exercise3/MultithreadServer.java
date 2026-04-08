package Exercise3;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class MultithreadServer {
    private ServerSocket serverSocket;

    public MultithreadServer(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }

    public void start() {
        try {
            while (!serverSocket.isClosed()) {
                Socket socket = serverSocket.accept();
                System.out.println("A new client has connected!");
                ClientHandler clientHandler = new ClientHandler(socket, this);

                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        } catch (IOException e) {
            // e.printStackTrace();
        }
    }

    public void closeServerSocket() {
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                System.out.println("All clients have left. Server is closing.");
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        MultithreadServer Multithreadserver = new MultithreadServer(serverSocket);
        Multithreadserver.start();
    }
}
