package exp12;

import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;

public class Server extends UnicastRemoteObject implements Hello {

    private static final long serialVersionUID = 1L;

    Server() throws RemoteException {}

    public String processTask(String clientId, int durationMs) {
        String thread = Thread.currentThread().getName();
        System.out.println("Handling " + clientId + " on " + thread);
        try {
            Thread.sleep(durationMs);
        } catch (InterruptedException e) {
        }
        return clientId + " done in " + durationMs + " ms by " + thread;
    }

    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            Naming.rebind("TaskServer", new Server());
            System.out.println("Server ready: TaskServer bound on port 1099");

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
        } catch (Exception e) {
            System.out.println("Server error: Registry port 1099 already in use (" + e.getClass().getSimpleName() + ")");

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
        }
    }
}
