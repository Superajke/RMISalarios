package Interface;

import java.io.Serializable;

public class SalariosResult implements Serializable {

  public final double[][] matriz;
  public final double[] totalPorEmpleado;
  public final double[] promedioPorMes;
  public final double totalGeneral;

  public SalariosResult(
    double[][] matriz,
    double[] totalPorEmpleado,
    double[] promedioPorMes,
    double totalGeneral
  ) {
    this.matriz = matriz;
    this.totalPorEmpleado = totalPorEmpleado;
    this.promedioPorMes = promedioPorMes;
    this.totalGeneral = totalGeneral;
  }
}
