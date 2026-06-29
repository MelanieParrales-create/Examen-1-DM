package DYlann;

import java.util.Scanner;

public class CreacionHorarioMensual {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== SISTEMA DE GESTIÓN DE CLÍNICA PRIVADA ===");
        System.out.println("--- Creación del Horario Mensual ---\n");

        System.out.println("--- Seleccionar Médico ---");
        System.out.println("1. Dr. Perez");
        System.out.println("2. Dra. Gomez");
        System.out.println("3. Dr. Rodriguez");

        String medico = "";
        boolean medicoValido = false;

        while (!medicoValido) {
            System.out.print("Seleccione el número del médico (1-3): ");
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

        System.out.print("\nSeleccionar Mes  ");
        String mes = teclado.nextLine();

        System.out.print("Definir los días en los que puede trabajar ");
        String diasHorarios = teclado.nextLine();

        System.out.print("Zona horaria? ejm mañana,tarde,noche ");
        String rangoHoras = teclado.nextLine();

        System.out.print("Asignar el número de despacho o consultorio");
        String despacho = teclado.nextLine();

        System.out.println("\nProcesando... Verificar los conflictos de horarios con otros médicos y despachos...");

        boolean horarioEstablecido = false;

        while (!horarioEstablecido) {
            System.out.println("\n¿Desea simular una colisión de horarios para verificar la validación?");
            System.out.println("1. No Horario libre de conflictos ");
            System.out.println("2. Sí Generar conflicto de espacio/médico");
            System.out.print("Seleccione una opción de prueba (1-2): ");
            String pruebaConflicto = teclado.nextLine();

            boolean hayConflictos = pruebaConflicto.equals("2");

            if (hayConflictos) {
                System.out.println("\nALERTA, Conflictos detectados: El " + despacho + " ya está ocupado en los días o rango de horas seleccionados.");
                System.out.println("El sistema lo redirigirá a redefinir los datos de asignación...");
            } else {
                System.out.println("\nNo se detectaron conflictos de agenda.");

                System.out.println("[Base de Datos] Guardando el horario para el " + medico + " en el mes de " + mes + ".");
                System.out.println("[Sistema] Horario publicado: " + diasHorarios + " de " + rangoHoras + " en " + despacho + ".");

                System.out.println("\nEl horario se generó correctamente.");
                horarioEstablecido = true;
            }
        }

        System.out.println("\nProceso de creación de horario mensual finalizado correctamente. [Fin]");
        teclado.close();
    }
}