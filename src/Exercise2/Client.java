package Exercise2;

import java.io.*;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 1234;

        try {
            Socket socket = new Socket(host, port);
            System.out.println("Connected to server!");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

            String msg, serverMsg;

            while (true) {
                // gửi message
                System.out.print("2311215: ");
                msg = keyboard.readLine();
                out.println(msg);

                if (msg.equalsIgnoreCase("bye")) {
                    System.out.println("Disconnected from server.");
                    break;
                }

                // nhận phản hồi
                serverMsg = in.readLine();
                if (serverMsg == null)
                    break;
                System.out.println("Server: " + serverMsg);
            }
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}