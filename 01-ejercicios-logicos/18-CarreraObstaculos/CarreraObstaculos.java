/*
 * Crea una función que evalúe si un/a atleta ha superado correctamente una
 * carrera de obstáculos.
 * - La función recibirá dos parámetros:
 *      - Un array que sólo puede contener String con las palabras
 *        "run" o "jump"
 *      - Un String que represente la pista y sólo puede contener "_" (suelo)
 *        o "|" (valla)
 * - La función imprimirá cómo ha finalizado la carrera:
 *      - Si el/a atleta hace "run" en "_" (suelo) y "jump" en "|" (valla)
 *        será correcto y no variará el símbolo de esa parte de la pista.
 *      - Si hace "jump" en "_" (suelo), se variará la pista por "x".
 *      - Si hace "run" en "|" (valla), se variará la pista por "/".
 * - La función retornará un Boolean que indique si ha superado la carrera.
 * Para ello tiene que realizar la opción correcta en cada tramo de la pista.
 */

import java.util.Arrays;
import java.util.Scanner;

public class CarreraObstaculos {

    public record ResultadoCarrera(boolean superada, String pistaFinal) { }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        System.out.print("Ingresa las acciones separadas por coma (ej. run,jump,run): ");
                        String accionesTexto = scanner.nextLine().trim();
                        System.out.print("Ingresa la pista con '_' y '|' (ej. _|_): ");
                        String pista = scanner.nextLine().trim();

                        String[] acciones = accionesTexto.isEmpty()
                                ? new String[0]
                                : Arrays.stream(accionesTexto.split(","))
                                        .map(String::trim)
                                        .toArray(String[]::new);

                        try {
                            Boolean superada = evaluarCarrera(acciones, pista);
                            System.out.println("Carrera superada: " + superada);
                        } catch (IllegalArgumentException e) {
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
        System.out.println("=== EVALUADOR DE CARRERA DE OBSTACULOS (JAVA) ===");
        System.out.println("1. Evaluar una carrera");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    public static Boolean evaluarCarrera(String[] acciones, String pista) {
        ResultadoCarrera resultado = simularCarrera(acciones, pista);
        System.out.println("Pista resultante: " + resultado.pistaFinal());
        return resultado.superada();
    }

    public static ResultadoCarrera simularCarrera(String[] acciones, String pista) {
        if (acciones == null || pista == null) {
            throw new IllegalArgumentException("Las acciones y la pista no pueden ser nulas.");
        }
        if (acciones.length != pista.length()) {
            throw new IllegalArgumentException(
                    "La cantidad de acciones (" + acciones.length + ") debe coincidir con la longitud de la pista (" + pista.length() + ")."
            );
        }

        StringBuilder pistaFinal = new StringBuilder(pista.length());
        boolean superada = true;

        for (int i = 0; i < pista.length(); i++) {
            String accion = acciones[i];
            char tramo = pista.charAt(i);

            if (!"run".equals(accion) && !"jump".equals(accion)) {
                throw new IllegalArgumentException("Accion invalida en posicion " + i + ": " + accion);
            }
            if (tramo != '_' && tramo != '|') {
                throw new IllegalArgumentException("Tramo de pista invalido en posicion " + i + ": " + tramo);
            }

            if ("run".equals(accion) && tramo == '_') {
                pistaFinal.append('_');
            } else if ("jump".equals(accion) && tramo == '|') {
                pistaFinal.append('|');
            } else if ("jump".equals(accion) && tramo == '_') {
                pistaFinal.append('x');
                superada = false;
            } else {
                pistaFinal.append('/');
                superada = false;
            }
        }

        return new ResultadoCarrera(superada, pistaFinal.toString());
    }

    private static void ejecutarPruebasRapidas() {
        String[][] accionesCasos = {
                {"run", "jump", "run", "jump"},
                {"run", "jump", "jump", "run"},
                {"jump", "run", "run", "jump"}
        };
        String[] pistas = {
                "_|_|",
                "_|_|",
                "_|_|"
        };

        for (int i = 0; i < pistas.length; i++) {
            System.out.printf("Caso %d -> ", i + 1);
            Boolean resultado = evaluarCarrera(accionesCasos[i], pistas[i]);
            System.out.println("Resultado Boolean: " + resultado);
        }
    }
}