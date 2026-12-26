package networking;

import java.io.*;
import java.net.*;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Mini project: group chat on this computer.
 * Server: java networking/RaghulChat.java server
 * Client: java networking/RaghulChat.java NAME
 */
public class RaghulChat {
    private static final int PORT = 5050;
    private static final Map<Socket, PrintWriter> CLIENTS = new ConcurrentHashMap<>();

    public static void main(String[] args) throws IOException {
        if (args.length == 0) System.out.println("Give 'server' or your name");
        else if (args[0].equals("server")) runServer();
        else runClient(args[0]);
    }

    private static void runServer() throws IOException {
        try (ServerSocket server = new ServerSocket(PORT, 50, InetAddress.getLoopbackAddress())) {
            System.out.println("Chat open on port " + PORT);
            while (true) {
                Socket client = server.accept();
                new Thread(() -> handle(client)).start();
            }
        }
    }

    private static void handle(Socket client) {
        String name = null;
        try (client; BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()))) {
            name = in.readLine();
            CLIENTS.put(client, new PrintWriter(client.getOutputStream(), true));
            broadcast(name + " joined");
            for (String line; (line = in.readLine()) != null; ) broadcast(name + ": " + line);
        } catch (IOException e) {
            System.out.println("Connection lost: " + e.getMessage());
        } finally {
            CLIENTS.remove(client);
            if (name != null) broadcast(name + " left");
        }
    }

    private static void broadcast(String message) {
        System.out.println(message);
        CLIENTS.values().forEach(out -> out.println(message));
    }

    private static void runClient(String name) throws IOException {
        try (Socket socket = new Socket(InetAddress.getLoopbackAddress(), PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Thread reader = new Thread(() -> {
                try {
                    for (String line; (line = in.readLine()) != null; ) System.out.println(line);
                } catch (IOException e) {
                    System.out.println("Disconnected");
                }
            });
            reader.setDaemon(true);
            reader.start();
            out.println(name);
            Scanner keyboard = new Scanner(System.in);
            while (keyboard.hasNextLine()) {
                String line = keyboard.nextLine();
                if (line.equals("/quit")) break;
                out.println(line);
            }
        }
    }
}
