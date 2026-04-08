package Exercise2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClientUI {
    private JFrame frame;
    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public ChatClientUI(String host, int port) {
        createUI();
        connect(host, port);
    }

    private void createUI() {
        frame = new JFrame("Chat Client");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 500);
        frame.setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(chatArea);

        messageField = new JTextField();
        sendButton = new JButton("Send");

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.add(new JLabel("You:"), BorderLayout.WEST);
        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        frame.getContentPane().setLayout(new BorderLayout(10, 10));
        frame.getContentPane().add(scrollPane, BorderLayout.CENTER);
        frame.getContentPane().add(inputPanel, BorderLayout.SOUTH);
        frame.setVisible(true);

        ActionListener sendAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        };

        sendButton.addActionListener(sendAction);
        messageField.addActionListener(sendAction);
    }

    private void connect(String host, int port) {
        try {
            socket = new Socket(host, port);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            appendChat("Connected to server at " + host + ":" + port);
            startMessageReader();
        } catch (IOException e) {
            appendChat("Unable to connect to server: " + e.getMessage());
            messageField.setEditable(false);
            sendButton.setEnabled(false);
        }
    }

    private void startMessageReader() {
        new Thread(() -> {
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    appendChat("Server: " + line);
                }
                appendChat("Server connection closed.");
            } catch (IOException e) {
                appendChat("Connection error: " + e.getMessage());
            } finally {
                closeConnection();
            }
        }).start();
    }

    private void sendMessage() {
        if (out == null) {
            return;
        }
        String message = messageField.getText().trim();
        if (message.isEmpty()) {
            return;
        }
        out.println(message);
        appendChat("You: " + message);
        messageField.setText("");

        if (message.equalsIgnoreCase("bye")) {
            closeConnection();
            appendChat("You left the chat.");
        }
    }

    private void appendChat(String message) {
        SwingUtilities.invokeLater(() -> {
            chatArea.append(message + "\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        });
    }

    private void closeConnection() {
        try {
            if (out != null) {
                out.close();
            }
            if (in != null) {
                in.close();
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException ignored) {
        } finally {
            SwingUtilities.invokeLater(() -> {
                messageField.setEditable(false);
                sendButton.setEnabled(false);
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChatClientUI("localhost", 1234));
    }
}
