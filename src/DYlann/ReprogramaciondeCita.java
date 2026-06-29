package DYlann;
import java.util.Scanner;
public class ReprogramaciondeCita {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("= SISTEMA DE GESTIÓN DE CLÍNICA PRIVADA=");
        System.out.println("--Reprogramar Cita ---\n");

        System.out.println("--- Buscar Cita Existente ---");
        System.out.print("Ingrese el código de la cita o el nombre del paciente: ");
        String busqueda = teclado.nextLine();

        boolean seEncontroCita = verificarExistenciaCita(busqueda);

        if (!seEncontroCita) {

            System.out.println("\nERROR, No se encontró la cita.");
            System.out.println("Fin del proceso de reprogramación. ");
        } else {

            System.out.println("\n[Sistema] Cita encontrada con éxito.");
            System.out.println(" Estado actual: Pendiente | Dr. Perez | Fecha: 2026-07-15 | Hora: 09:00");


            boolean reprogramacionExitosa = false;

            while (!reprogramacionExitosa) {

                System.out.println("\n[Sistema] Mostrando opciones de reprogramación disponibles:");
                System.out.println("1. Nueva Fecha: 2026-07-20 | Hora: 10:00 | Dra. Gomez (Disponible)");
                System.out.println("2. Nueva Fecha: 2026-07-22 | Hora: 03:00 | Dr. Perez  (Disponible)");
                System.out.println("3. Nueva Fecha: 2026-07-25 | Hora: 08:00 | Dr. Rodriguez (NO DISPONIBLE)");


                String nuevaFecha = "";
                String nuevaHora = "";
                String nuevoMedico = "";
                boolean opcionValida = false;

                while (!opcionValida) {
                    System.out.print("\nSeleccione el número de su nueva opción (1-3): ");
                    String opcion = teclado.nextLine();

                    switch (opcion) {
                        case "1":
                            nuevaFecha = "2026-07-20";
                            nuevaHora = "10:00";
                            nuevoMedico = "Dra. Gomez";
                            opcionValida = true;
                            break;
                        case "2":
                            nuevaFecha = "2026-07-22";
                            nuevaHora = "15:00";
                            nuevoMedico = "Dr. Perez";
                            opcionValida = true;
                            break;
                        case "3":
                            nuevaFecha = "2026-07-25";
                            nuevaHora = "08:00";
                            nuevoMedico = "Dr. Rodriguez";
                            opcionValida = true;
                            break;
                        default:
                            System.out.println("ERROR, Opción inválida. Seleccione un número del 1 al 3.");
                            break;
                    }
                }

                System.out.println("\nVerificando... Datos seleccionados: " + nuevoMedico + " para el " + nuevaFecha + " a las " + nuevaHora);

                boolean estaDisponible = verificarDisponibilidadNuevaCita(nuevoMedico);

                if (estaDisponible) {

                    System.out.println("[Base de Datos] Actualizando registro de la cita...");
                    actualizarCitaEnBaseDeDatos(nuevoMedico, nuevaFecha, nuevaHora);

                    System.out.println("\n Su cita ha sido reprogramada");
                    System.out.println("Nuevo horario: " + nuevaFecha + " a las " + nuevaHora + " con " + nuevoMedico);

                    reprogramacionExitosa = true;
                } else {
                    System.out.println("\nALERTA, El horario o médico seleccionado ya no se encuentra disponible.");
                    System.out.println("El sistema lo redirigirá a mostrar otras opciones disponibles...");

                }
            }

            System.out.println("\nProceso de reprogramación finalizado correctamente. [Fin]");
        }
        teclado.close();
    }
    public static boolean verificarExistenciaCita(String busqueda) {
        if (busqueda.equalsIgnoreCase("error") || busqueda.trim().isEmpty()) {
            return false;
        }
        return true;
    }
    public static boolean verificarDisponibilidadNuevaCita(String medico) {
        if (medico.contains("Rodriguez")) {
            return false;
        }
        return true;
    }
    public static void actualizarCitaEnBaseDeDatos(String medico, String fecha, String hora) {
        System.out.println("[Base de Datos], Cambios guardados en el servidor exitosamente.");
    }
}