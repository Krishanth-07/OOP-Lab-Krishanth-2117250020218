import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter server host: ");
        String host = sc.nextLine();
        System.out.print("Enter message: ");
        String message = sc.hasNextLine() ? sc.nextLine() : "";

        try {
            InetAddress local = InetAddress.getLocalHost();
            System.out.println("Client host: " + local.getHostName() + " / " + local.getHostAddress());

            Socket socket = new Socket(host, 5000);
            System.out.println("Client: Connected Successfully");

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.println(message);
            System.out.println("Client received: " + in.readLine());

            socket.close();
            System.out.println("Client: Socket Closed");
        } catch (UnknownHostException e) {
            System.out.println("Unknown host: " + host + ". Please check the server address.");
        } catch (ConnectException e) {
            System.out.println("Unable to connect to the server.");
        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
