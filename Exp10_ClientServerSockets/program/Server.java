// Server.java
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of clients to serve: ");
        int clients = sc.nextInt();

        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server started on port 5000, waiting for client...");

            for (int i = 1; i <= clients; i++) {
                Socket socket = serverSocket.accept();
                System.out.println("Server: Client " + i + " Connected");

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                String message = in.readLine();
                System.out.println("Received: " + message);
                out.println("Reply: Welcome Client");

                socket.close();
                System.out.println("Server: Connection Closed");
            }
        } catch (BindException e) {
            System.out.println("Server error: Port 5000 is already in use.");
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
