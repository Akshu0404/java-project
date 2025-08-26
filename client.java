import java.io.*;
import java.net.*;

public class client {
    private static final String SERVER_IP = "localhost";
    private static final int SERVER_PORT = 12345;

    public static void main(String[] args) {
        try (
            Socket socket = new Socket(SERVER_IP, SERVER_PORT);
            BufferedReader consoleInput = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader serverInput = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter serverOutput = new PrintWriter(socket.getOutputStream(), true);
        ) {
            System.out.println("[CONNECTED] You can start chatting. Type messages:");

            // Thread to read messages from the server
            Thread readerThread = new Thread(() -> {
                String response;
                try {
                    while ((response = serverInput.readLine()) != null) {
                        System.out.println(response);
                    }
                } catch (IOException e) {
                    System.out.println("[DISCONNECTED FROM SERVER]");
                }
            });
            readerThread.start();

            // Main thread to send messages
            String userInput;
            while ((userInput = consoleInput.readLine()) != null) {
                serverOutput.println(userInput);
            }

        } catch (IOException e) {
            System.out.println("[ERROR] Unable to connect to server.");
            e.printStackTrace();
        }
    }
}
