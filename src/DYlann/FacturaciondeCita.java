package DYlann;

import java.util.Scanner;

public class FacturaciondeCita {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("= SISTEMA DE GESTIÓN DE CLINICA PRIVADA =");
        System.out.println("--- Facturación de Cita ---\n");

        System.out.println("--- Buscar Cita a Facturar ---");
        System.out.print("Ingrese el código de la cita o el nombre del paciente: ");
        String busqueda = teclado.nextLine();

        boolean seEncontroCita = verificarExistenciaCita(busqueda);

        if (!seEncontroCita) {
            System.out.println("\nERROR, No se encontró la cita.");
            System.out.println("Fin del proceso de facturación ");
        } else {
            System.out.println("\n[Sistema] Cita encontrada con éxito.");
            System.out.println("[Sistema] Se verifica el estado actual de la cita...");

            String estadoActual = obtenerEstadoCita(busqueda);
            System.out.println(">> Estado actual de la cita: " + estadoActual);

            if (!estadoActual.equalsIgnoreCase("Atendido")) {
                System.out.println("\nERROR, No se puede facturar cita por no ser Atendido.");
                System.out.println("Fin del proceso de facturación ");
            } else {
                System.out.println("\n--- Registro de Servicios ---");
                System.out.println("Seleccione el servicio recibido:");
                System.out.println("1. Consulta General (Diagnóstico)");
                System.out.println("2. Tratamiento Especializado (Procedimiento)");
                System.out.println("3. Ambos (Consulta + Procedimiento)");

                    double costoServicio = 0;
                boolean servicioValido = false;

                while (!servicioValido) {
                    System.out.print("Seleccione una opción (1-3): ");
                    String opcionServicio = teclado.nextLine();

                    switch (opcionServicio) {
                        case "1":
                            costoServicio = 25000;
                            servicioValido = true;
                            break;
                        case "2":
                            costoServicio = 40000;
                            servicioValido = true;
                            break;
                        case "3":
                            costoServicio = 65000;
                            servicioValido = true;
                            break;
                        default:
                            System.out.println("ERROR, Opción inválida. Seleccione un número del 1 al 3.");
                            break;
                    }
                }

                System.out.println("\nCalculando... Calcular Total a pagar...");
                double totalPagar = costoServicio;
                System.out.println(" Total calculado a pagar: ₡" + totalPagar);

                System.out.println("\n[Procesando...] Se Genera una factura.");
                System.out.println("=========================================");
                System.out.println("           FACTURA ELECTRÓNICA           ");
                System.out.println("=========================================");
                System.out.println(" Paciente/Código: " + busqueda);
                System.out.println(" Detalle: Servicio Clínico ");
                System.out.println(" Total Final: ₡" + totalPagar);
                System.out.println("=========================================");

                guardarFacturaBaseDatos(busqueda, totalPagar);

                System.out.println("\nProceso de facturación finalizado correctamente ");
            }
        }

        teclado.close();
    }

    public static boolean verificarExistenciaCita(String busqueda) {
        if (busqueda.equalsIgnoreCase("error") || busqueda.trim().isEmpty()) {
            return false;
        }
        return true;
    }

    public static String obtenerEstadoCita(String busqueda) {
        if (busqueda.equalsIgnoreCase("no atendido")) {
            return "Pendiente";
        }
        return "Atendido";
    }

    public static void guardarFacturaBaseDatos(String busqueda, double total) {
        System.out.println("\n[Base de Datos] La factura se guarda en la base de datos.");
        System.out.println("[Base de Datos], Registro de pago almacenado exitosamente.");
    }
}