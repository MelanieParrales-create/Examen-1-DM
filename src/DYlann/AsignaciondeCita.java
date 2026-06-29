package DYlann;

import java.util.Scanner;

public class AsignaciondeCita {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("= SISTEMA DE GESTIÓN DE CLINICA PRIVADA =");
        System.out.println("--- Proceso: Asignar Cita ---\n");

        System.out.println("[Sistema] Especialidades disponibles:");
        System.out.println("1. General");
        System.out.println("2. Pediatría");
        System.out.println("3. Odontología");
        System.out.println("4. Cardiología");

        String especialidad = "";
        boolean opcionValida = false;

        while (!opcionValida) {
            System.out.print("\nSeleccione el número de la especialidad deseada (1-4): ");
            String opcion = teclado.nextLine();

            switch (opcion) {
                case "1":
                    especialidad = "General";
                    opcionValida = true;
                    break;
                case "2":
                    especialidad = "Pediatría";
                    opcionValida = true;
                    break;
                case "3":
                    especialidad = "Odontología";
                    opcionValida = true;
                    break;
                case "4":
                    especialidad = "Cardiología";
                    opcionValida = true;
                    break;
                default:
                    System.out.println("[ERROR] Opción inválida. Por favor, marque un número del 1 al 4.");
                    break;
            }
        }

        boolean citaProgramada = false;

        while (!citaProgramada) {
            System.out.println("\n[Sistema] Buscando médicos para la especialidad: " + especialidad);
            mostrarMedicosDisponibles(especialidad);

            String medico = "";
            String fecha = "";
            String hora = "";
            boolean medicoValido = false;

            while (!medicoValido) {
                System.out.print("\nSeleccione el número del médico que desea elegir (1-3): ");
                String opcionMedico = teclado.nextLine();

                switch (opcionMedico) {
                    case "1":
                        medico = "Dr. Perez";
                        fecha = "2026-07-15";
                        hora = "09:00";
                        medicoValido = true;
                        break;
                    case "2":
                        medico = "Dra. Gomez";
                        fecha = "2026-07-15";
                        hora = "02:00";
                        medicoValido = true;
                        break;
                    case "3":
                        medico = "Dr. Rodriguez (NO DISPONIBLE)";
                        fecha = "2026-07-15";
                        hora = "04:00";
                        medicoValido = true;
                        break;
                    default:
                        System.out.println("[ERROR] Opción inválida. Seleccione un número del 1 al 3.");
                        break;
                }
            }

            System.out.println("\nHa seleccionado al " + medico + " para el " + fecha + " a las " + hora);

            boolean estaDisponible = verificarDisponibilidad(medico);

            if (estaDisponible) {
                System.out.println("\n[OK] ¡Cita programada con éxito con el/la " + medico + "!");
                guardarEnBaseDeDatos(medico, especialidad, fecha, hora);
                citaProgramada = true;
            } else {
                System.out.println("\n[ALERTA] El médico o el horario seleccionado NO está disponible.");
                System.out.println("Regresando automáticamente a la lista de selección...");
            }
        }

        System.out.println("\nProceso de asignación finalizado correctamente. [Fin]");
        teclado.close();
    }

    public static void mostrarMedicosDisponibles(String especialidad) {
        System.out.println(">> Lista de médicos para " + especialidad + ":");
        System.out.println("1. Dr. Pérez     | Fecha: 2026-07-15 | Hora: 09:00 | Despacho: Consultorio 101");
        System.out.println("2. Dra. Gómez    | Fecha: 2026-07-15 | Hora: 02:00 | Despacho: Consultorio 102");
        System.out.println("3. Dr. Rodríguez | Fecha: 2026-07-15 | Hora: 04:00 | Despacho: Consultorio 103 (Cupos llenos)");
    }

    public static boolean verificarDisponibilidad(String medico) {
        if (medico.contains("Rodríguez")) {
            return false;
        }
        return true;
    }

    public static void guardarEnBaseDeDatos(String medico, String especialidad, String fecha, String hora) {
        System.out.println("[Base de Datos] Guardando registro: Cita con " + medico + " de " + especialidad + " para el " + fecha + " a las " + hora + " hs.");
        System.out.println("[Base de Datos] -> ¡Registro guardado exitosamente!");
    }
}