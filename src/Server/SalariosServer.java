package Server;

import Implement.SalariosImplement;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class SalariosServer {

  public static void main(String[] args) throws Exception {
    Registry reg = LocateRegistry.createRegistry(1099);
    reg.rebind("Salarios", new SalariosImplement());
    System.out.println("Servidor de salarios iniciado");
  }
}
