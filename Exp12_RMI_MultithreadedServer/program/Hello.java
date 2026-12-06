package exp12;

import java.rmi.*;

public interface Hello extends Remote {
    String processTask(String clientId, int durationMs) throws RemoteException;
}
