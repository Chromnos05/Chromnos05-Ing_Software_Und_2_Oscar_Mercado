package com.taller;

import com.taller.modelo.EquipoReparacion;
import com.taller.servicio.SistemaTaller;
import java.util.Scanner;

/**
 * Clase principal del Taller de Computadores.
 * Proporciona un menu interactivo por consola para gestionar
 * los equipos de computo ingresados al taller.
 * Todas las operaciones tienen manejo de errores con try-catch.
 */
public class Main {

    /**
     * Punto de entrada del programa. Muestra el menu principal
     * en un bucle hasta que el usuario selecciona la opcion de salir.
     *
     * @param args argumentos de linea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        SistemaTaller taller = new SistemaTaller();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n========= TALLER DE COMPUTADORES =========");
            System.out.println("1. Registrar equipo");
            System.out.println("2. Ver todos los equipos registrados");
            System.out.println("3. Ver equipos pendientes");
            System.out.println("4. Procesar siguiente equipo");
            System.out.println("5. Ver historial de equipos procesados");
            System.out.println("6. Buscar equipo por codigo de servicio");
            System.out.println("7. Cancelar equipo pendiente");
            System.out.println("8. Deshacer ultimo procesamiento");
            System.out.println("9. Ver cantidad de equipos");
            System.out.println("10. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                String entrada = scanner.nextLine().trim();
                if (entrada.isEmpty()) {
                    System.out.println("Debe ingresar un numero del 1 al 10.");
                    continue;
                }
                opcion = Integer.parseInt(entrada);

                switch (opcion) {
                    case 1:
                        registrarEquipo(scanner, taller);
                        break;
                    case 2:
                        System.out.println("\n--- TODOS LOS EQUIPOS ---");
                        System.out.println(taller.mostrarTodosLosEquipos());
                        break;
                    case 3:
                        System.out.println("\n--- EQUIPOS PENDIENTES ---");
                        System.out.println(taller.mostrarEquiposPendientes());
                        break;
                    case 4:
                        procesarSiguiente(taller);
                        break;
                    case 5:
                        System.out.println("\n--- HISTORIAL DE PROCESADOS ---");
                        System.out.println(taller.mostrarHistorialProcesados());
                        break;
                    case 6:
                        buscarPorCodigo(scanner, taller);
                        break;
                    case 7:
                        cancelarEquipo(scanner, taller);
                        break;
                    case 8:
                        deshacerProcesamiento(taller);
                        break;
                    case 9:
                        System.out.println("\nEquipos registrados: " + taller.contarEquipos());
                        break;
                    case 10:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion no valida. Ingrese un numero del 1 al 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero valido.");
                opcion = 0;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                opcion = 0;
            }
        } while (opcion != 10);

        scanner.close();
    }

    /**
     * Solicita los datos del equipo al usuario y lo registra en el sistema.
     *
     * @param scanner Scanner para leer la entrada del usuario
     * @param taller  instancia del sistema del taller
     */
    private static void registrarEquipo(Scanner scanner, SistemaTaller taller) {
        System.out.println("\n--- REGISTRAR EQUIPO ---");
        System.out.print("Codigo de servicio: ");
        String codigo = scanner.nextLine().trim();
        System.out.print("Nombre del cliente: ");
        String cliente = scanner.nextLine().trim();
        System.out.print("Descripcion del problema: ");
        String problema = scanner.nextLine().trim();
        System.out.print("Tipo de equipo (laptop/desktop/tablet): ");
        String tipo = scanner.nextLine().trim();
        System.out.print("Tecnico asignado: ");
        String tecnico = scanner.nextLine().trim();

        EquipoReparacion equipo = new EquipoReparacion(
                codigo, cliente, problema, tipo, tecnico);
        taller.registrarEquipo(equipo);
        System.out.println("Equipo registrado exitosamente.");
    }

    /**
     * Procesa el siguiente equipo en la cola de pendientes.
     *
     * @param taller instancia del sistema del taller
     */
    private static void procesarSiguiente(SistemaTaller taller) {
        EquipoReparacion procesado = taller.procesarSiguiente();
        System.out.println("\nEquipo procesado:");
        System.out.println(procesado.toString());
    }

    /**
     * Busca un equipo por su codigo de servicio y lo muestra.
     *
     * @param scanner Scanner para leer el codigo ingresado
     * @param taller  instancia del sistema del taller
     */
    private static void buscarPorCodigo(Scanner scanner, SistemaTaller taller) {
        System.out.println("\n--- BUSCAR EQUIPO ---");
        System.out.print("Ingrese el codigo de servicio: ");
        String codigo = scanner.nextLine().trim();
        EquipoReparacion equipo = taller.buscarPorCodigo(codigo);
        System.out.println(equipo.toString());
    }

    /**
     * Cancela un equipo pendiente identificado por su codigo.
     *
     * @param scanner Scanner para leer el codigo ingresado
     * @param taller  instancia del sistema del taller
     */
    private static void cancelarEquipo(Scanner scanner, SistemaTaller taller) {
        System.out.println("\n--- CANCELAR EQUIPO PENDIENTE ---");
        System.out.print("Ingrese el codigo de servicio del equipo a cancelar: ");
        String codigo = scanner.nextLine().trim();
        taller.cancelarEquipoPendiente(codigo);
        System.out.println("Equipo cancelado exitosamente.");
    }

    /**
     * Deshace el ultimo procesamiento realizado.
     * El equipo regresa a la cola de pendientes.
     *
     * @param taller instancia del sistema del taller
     */
    private static void deshacerProcesamiento(SistemaTaller taller) {
        taller.deshacerUltimoProcesamiento();
        System.out.println("Ultimo procesamiento deshecho. El equipo regreso a la cola de pendientes.");
    }
}
