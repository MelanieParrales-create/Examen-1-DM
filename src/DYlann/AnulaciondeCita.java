package DYlann;

import java.util.Scanner;

public class AnulaciondeCita {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("= SISTEMA DE GESTIÓN DE CLÍNICA PRIVADA =");
        System.out.println("--Anulación de Cita ---\n");

        System.out.println("--- Buscar Cita que quiera anular ---");
        System.out.print("Ingrese el código de la cita o el nombre del paciente: ");
        String busqueda = teclado.nextLine();

        boolean seEncontroCita = verificarExistenciaCita(busqueda);

        if (!seEncontroCita) {
            System.out.println("\nERROR, No se encontró la cita");
            System.out.println("Fin del proceso de anulación ");
        } else {
            System.out.println("\n[Sistema] Cita encontrada con éxito.");
            System.out.println(">> Estado actual: Pendiente | Dr. Pérez | Fecha: 2026-07-15 | Hora: 09:00");



            boolean decisionTomada = false;

            while (!decisionTomada) {
                System.out.println("\n- Confirmar Anulación de Cita -");
                System.out.println("1. Sí, deseo anular la cita.");
                System.out.println("2. No, decido continuar con la cita activa ");
                System.out.print("Seleccione una opción (1-2): ");
                String opcion = teclado.nextLine();

                switch (opcion) {
                    case "1":
                        System.out.println("\nProcesando... Se actualiza el estado a Anulada.");
                        actualizarEstadoAnulada();

                        System.out.println("[Base de Datos] Se actualiza la base de datos y se libera el espacio.");
                        liberarEspacioBaseDatos();

                        decisionTomada = true;
                        break;

                    case "2":
                        System.out.println("\nRegresando a la pestaña anterior de la opción de anulación...");
                        break;

                    default:
                        System.out.println("ERROR, Opción inválida. Seleccione 1 o 2.");
                        break;
                }
            }

            System.out.println("\nProceso de anulación finalizado correctamente.");
        }

        teclado.close();
    }
    public static boolean verificarExistenciaCita(String busqueda) {
        if (busqueda.equalsIgnoreCase("error") || busqueda.trim().isEmpty()) {
            return false;
        }
        return true;
    }
    public static void actualizarEstadoAnulada() {
        System.out.println("[Sistema]  Estado de la cita cambiado a: ANULADA.");
    }
    public static void liberarEspacioBaseDatos() {
        System.out.println("[Base de Datos]  Agenda liberada para este horario con exito");
    }
}
