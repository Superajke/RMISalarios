package Client;

import Interface.SalariosInterface;
import Interface.SalariosResult;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.rmi.Naming;
import java.util.Locale;

public class SalariosClient {

  private static String fmtUSD(double v) {
    return String.format(Locale.US, "%,.0f USD", v);
  }

  public static void main(String[] args) throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    System.out.print("Número de empleados: ");
    int empleados = Integer.parseInt(br.readLine());

    System.out.print("Número de meses: ");
    int meses = Integer.parseInt(br.readLine());

    SalariosInterface srv = (SalariosInterface) Naming.lookup(
      "rmi://localhost:1099/Salarios"
    );
    SalariosResult res = srv.procesarSalarios(empleados, meses);

    System.out.println("\nTotal pagado por empleado:");
    for (int i = 0; i < res.totalPorEmpleado.length; i++) {
      System.out.println(
        "Empleado " + (i + 1) + ": " + fmtUSD(res.totalPorEmpleado[i])
      );
    }

    System.out.println("\nPromedio pagado por mes:");
    for (int j = 0; j < res.promedioPorMes.length; j++) {
      System.out.println(
        "Mes " + (j + 1) + ": " + fmtUSD(res.promedioPorMes[j])
      );
    }

    System.out.println(
      "\nTotal general pagado en la matriz: " + fmtUSD(res.totalGeneral)
    );
  }
}
