import java.io.*;
import java.net.*;

public class ASCIIServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(8080)) {
            System.out.println("Server is listening on port 8080...");
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            // Input and output streams
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                int num = Integer.parseInt(inputLine);
                if (num == -1) {
                    System.out.println("End of data received.");
                    break;
                }
                char character = (char) num;
                System.out.println("Received integer: " + num + ", converted to: " + character);
                out.println(character);
            }

            socket.close();
            System.out.println("Server stopped.");
        } catch (IOException e) {
            System.out.println("Server exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}