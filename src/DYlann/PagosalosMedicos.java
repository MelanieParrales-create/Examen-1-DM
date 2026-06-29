package DYlann;

import java.util.Scanner;

public class PagosalosMedicos {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== SISTEMA DE GESTIÓN DE CLINICA PRIVADA ===");
        System.out.println("--- Pagos a los Médicos ---\n");

        System.out.println("--- Selección de Médico ---");
        System.out.println("1. Dr. Perez");
        System.out.println("2. Dra. Gomez");
        System.out.println("3. Dr. Rodriguez");

        String medico = "";
        boolean medicoValido = false;

        while (!medicoValido) {
            System.out.print("Seleccione el número del médico (1-3) ");
            String opcionMedico = teclado.nextLine();

            switch (opcionMedico) {
                case "1":
                    medico = "Dr. Perez";
                    medicoValido = true;
                    break;
                case "2":
                    medico = "Dra. Gomez";
                    medicoValido = true;
                    break;
                case "3":
                    medico = "Dr. Rodriguez";
                    medicoValido = true;
                    break;
                default:
                    System.out.println("ERROR, Opción inválida. Seleccione un número del 1 al 3.");
                    break;
            }
        }

        System.out.println("\n--- Selección de Rango de Tiempo ---");
        System.out.print("Ingrese la fecha del periodo de inicio, en forma de dia");
        String fechaDesde = teclado.nextLine();
        System.out.print("Ingrese la fecha del periodo final, en forma de dia");
        String fechaHasta = teclado.nextLine();

        System.out.println("\nProcesando... Obtener boleta de las citas atendidas...");
        System.out.println("[Sistema] Citas encontradas en el rango seleccionado para " + medico );

        System.out.println("\nProcesando... Se calculan Horas trabajadas / servicios atendidos / Total a pagar...");
        int horasTrabajadas = 45;
        int serviciosAtendidos = 30;
        double pagoPorHora = 12000.0;
        double totalPago = horasTrabajadas * pagoPorHora;

        System.out.println(">> Horas totales: " + horasTrabajadas);
        System.out.println(">> Servicios totales: " + serviciosAtendidos);
        System.out.println(">> Total calculado a pagar: ₡" + totalPago);

        System.out.println("\n[Procesando...] Generar recibo de pago...");
        System.out.println("=========================================");
        System.out.println("            COMPROBANTE DE PAGO          ");
        System.out.println("=========================================");
        System.out.println(" Beneficiario: " + medico);
        System.out.println(" Periodo: " + fechaDesde + " al " + fechaHasta);
        System.out.println(" Monto Neto: ₡" + totalPago);
        System.out.println("=========================================");

        System.out.println("\n[Base de Datos] Se guarda boleta en el sistema");

        System.out.println("\nLa boleta se genera correctamente");

        System.out.println("\nProceso de pago a médicos finalizado correctamente");
        teclado.close();
    }
}