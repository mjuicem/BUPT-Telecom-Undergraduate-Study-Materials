import java.io.*;
import java.net.*;

public class ASCIIClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("127.0.0.1", 8080)) {
            System.out.println("Connected to server.");

            // Input and output streams
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Send integers from 97 to 122
            for (int i = 97; i <= 122; i++) {
                System.out.println("Sending: " + i);
                out.println(i);
            }

            // Send -1 to indicate end of data
            out.println(-1);
            System.out.println("End of data sent.");

            // Read and print responses from the server
            String response;
            while ((response = in.readLine()) != null) {
                System.out.println("Received: " + response);
            }

            System.out.println("Client stopped.");
        } catch (IOException e) {
            System.out.println("Client exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}