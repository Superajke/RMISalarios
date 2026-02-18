package Implement;

import Interface.SalariosInterface;
import Interface.SalariosResult;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Random;

public class SalariosImplement
  extends UnicastRemoteObject
  implements SalariosInterface {

  private static final int MIN_SALARIO = 2_000;
  private static final int MAX_SALARIO = 6_000;

  private final Random r = new Random();

  public SalariosImplement() throws RemoteException {
    super();
  }

  @Override
  public SalariosResult procesarSalarios(int empleados, int meses)
    throws RemoteException {
    if (empleados <= 0 || meses <= 0) {
      throw new RemoteException("Empleados y meses deben ser > 0");
    }

    double[][] m = new double[empleados][meses];
    double[] totalEmp = new double[empleados];
    double[] sumaMes = new double[meses];
    double totalGeneral = 0.0;

    for (int i = 0; i < empleados; i++) {
      for (int j = 0; j < meses; j++) {
        int salarioInt =
          MIN_SALARIO + r.nextInt((MAX_SALARIO - MIN_SALARIO) + 1);
        double salario = salarioInt;

        m[i][j] = salario;
        totalEmp[i] += salario;
        sumaMes[j] += salario;
        totalGeneral += salario;
      }
    }

    double[] promMes = new double[meses];
    for (int j = 0; j < meses; j++) {
      promMes[j] = Math.round(sumaMes[j] / empleados);
    }

    for (int i = 0; i < empleados; i++) {
      totalEmp[i] = Math.round(totalEmp[i]);
    }
    totalGeneral = Math.round(totalGeneral);

    return new SalariosResult(m, totalEmp, promMes, totalGeneral);
  }
}
