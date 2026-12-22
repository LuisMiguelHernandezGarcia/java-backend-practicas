/*
 * Crea una función que reciba días, horas, minutos y segundos (como enteros)
 * y retorne su resultado en milisegundos.
 */

import java.util.Scanner;

public class TiempoAMilisegundos {

    private static final long MS_POR_SEGUNDO = 1_000L;
    private static final long SEGUNDOS_POR_MINUTO = 60L;
    private static final long MINUTOS_POR_HORA = 60L;
    private static final long HORAS_POR_DIA = 24L;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        try {
                            int dias = leerEntero(scanner, "Ingresa los dias: ");
                            int horas = leerEntero(scanner, "Ingresa las horas: ");
                            int minutos = leerEntero(scanner, "Ingresa los minutos: ");
                            int segundos = leerEntero(scanner, "Ingresa los segundos: ");

                            long totalMs = convertirAMilisegundos(dias, horas, minutos, segundos);
                            System.out.println("Total en milisegundos: " + totalMs);
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Debes ingresar numeros enteros validos.");
                        } catch (IllegalArgumentException | ArithmeticException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    case "2" -> ejecutarPruebasRapidas();
                    case "0" -> {
                        continuar = false;
                        System.out.println("Saliendo del programa...");
                    }
                    default -> System.out.println("Opcion no valida. Intenta de nuevo.");
                }
                System.out.println();
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("=== CONVERTIDOR DE TIEMPO A MILISEGUNDOS (JAVA) ===");
        System.out.println("1. Convertir dias, horas, minutos y segundos");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    public static long convertirAMilisegundos(int dias, int horas, int minutos, int segundos) {
        if (dias < 0 || horas < 0 || minutos < 0 || segundos < 0) {
            throw new IllegalArgumentException("Los valores de tiempo no pueden ser negativos.");
        }

        long totalSegundos = Math.multiplyExact((long) dias, HORAS_POR_DIA * MINUTOS_POR_HORA * SEGUNDOS_POR_MINUTO);
        totalSegundos = Math.addExact(totalSegundos, Math.multiplyExact((long) horas, MINUTOS_POR_HORA * SEGUNDOS_POR_MINUTO));
        totalSegundos = Math.addExact(totalSegundos, Math.multiplyExact((long) minutos, SEGUNDOS_POR_MINUTO));
        totalSegundos = Math.addExact(totalSegundos, (long) segundos);

        return Math.multiplyExact(totalSegundos, MS_POR_SEGUNDO);
    }

    private static void ejecutarPruebasRapidas() {
        int[][] casos = {
                {0, 0, 0, 1},
                {0, 0, 1, 0},
                {0, 1, 0, 0},
                {1, 0, 0, 0},
                {2, 5, 30, 15}
        };

        for (int[] c : casos) {
            long ms = convertirAMilisegundos(c[0], c[1], c[2], c[3]);
            System.out.printf("%dd %dh %dm %ds -> %d ms%n", c[0], c[1], c[2], c[3], ms);
        }
    }
}