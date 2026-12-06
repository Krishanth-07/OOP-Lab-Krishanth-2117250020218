package exp12;

import java.rmi.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of clients: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter client ID (# = client number): ");
        String prefix = sc.nextLine().trim();
        System.out.print("Enter task duration(s) in ms: ");
        String[] d = sc.nextLine().trim().split("\\s+");

        if (n == 0) {
            System.out.println("No clients started. Server stays idle.");
        }

        Thread[] threads = new Thread[n];
        long start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) {
            final String id = prefix.replace("#", String.valueOf(i + 1));
            final int ms = Integer.parseInt(d[Math.min(i, d.length - 1)]);
            threads[i] = new Thread(() -> {
                try {
                    long t0 = System.currentTimeMillis();
                    Hello h = (Hello) Naming.lookup("rmi://localhost/TaskServer");
                    String reply = h.processTask(id, ms);
                    long t = System.currentTimeMillis() - t0;
                    if (n <= 10) System.out.println(reply + " (response " + t + " ms)");
                } catch (Exception e) {
                    System.out.println(id + ": lookup/connect failed - " + e.getClass().getSimpleName());
                }
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        if (n > 0) {
            System.out.println("All " + n + " requests completed. Total time = "
                    + (System.currentTimeMillis() - start) + " ms");
        }

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
