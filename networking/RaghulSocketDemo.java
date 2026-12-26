package networking;

import java.io.*;
import java.net.*;

/** Server and client in one program, plus URI/URL parts. */
public class RaghulSocketDemo {
    static void serveOnce(ServerSocket server) {
        try (Socket client = server.accept();
             BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
             PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
            for (String line; (line = in.readLine()) != null; ) out.println(line.split("\\s+").length + " words");
        } catch (IOException e) {
            System.out.println("server: " + e.getMessage());
        }
    }

    public static void main(String[] args) throws Exception {
        URL url = URI.create("https://example.com:8443/search?q=java#top").toURL();
        System.out.println(url.getHost() + " | " + url.getPort() + " | " + url.getPath() + " | " + url.getQuery());

        try (ServerSocket server = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) { // 0 = any free port
            Thread thread = new Thread(() -> serveOnce(server));
            thread.start();
            try (Socket socket = new Socket(server.getInetAddress(), server.getLocalPort());
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                out.println("sockets carry plain bytes");
                System.out.println("server says: " + in.readLine());
            }
            thread.join();
        }
    }
}
