package Interface;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SalariosInterface extends Remote {
  SalariosResult procesarSalarios(int empleados, int meses)
    throws RemoteException;
}
