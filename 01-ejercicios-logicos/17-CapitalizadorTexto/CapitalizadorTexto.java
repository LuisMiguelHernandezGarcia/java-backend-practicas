/*
 * Crea una función que reciba un String de cualquier tipo y se encargue de
 * poner en mayúscula la primera letra de cada palabra.
 * - No se pueden utilizar operaciones del lenguaje que
 *   lo resuelvan directamente.
 */

import java.util.Scanner;

public class CapitalizadorTexto {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        System.out.print("Ingresa el texto a capitalizar: ");
                        String texto = scanner.nextLine();
                        String resultado = capitalizarPalabras(texto);
                        System.out.println("Resultado: " + resultado);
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
        System.out.println("=== CAPITALIZADOR DE PALABRAS (JAVA) ===");
        System.out.println("1. Capitalizar un texto");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    public static String capitalizarPalabras(String texto) {
        if (texto == null || texto.isEmpty()) {
            return texto;
        }

        StringBuilder salida = new StringBuilder(texto.length());
        boolean inicioDePalabra = true;

        for (int i = 0; i < texto.length(); i++) {
            char actual = texto.charAt(i);

            if (esSeparador(actual)) {
                salida.append(actual);
                inicioDePalabra = true;
            } else if (inicioDePalabra) {
                salida.append(aMayusculaManual(actual));
                inicioDePalabra = false;
            } else {
                salida.append(aMinusculaManual(actual));
            }
        }

        return salida.toString();
    }

    private static boolean esSeparador(char c) {
        return c == ' ' || c == '\t' || c == '\n' || c == '\r'
                || c == '-' || c == '_' || c == '/' || c == '(' || c == '[' || c == '{';
    }

    private static char aMayusculaManual(char c) {
        if (c >= 'a' && c <= 'z') {
            return (char) (c - ('a' - 'A'));
        }
        return switch (c) {
            case '\u00e1' -> '\u00c1'; // a aguda -> A aguda
            case '\u00e9' -> '\u00c9'; // e aguda -> E aguda
            case '\u00ed' -> '\u00cd'; // i aguda -> I aguda
            case '\u00f3' -> '\u00d3'; // o aguda -> O aguda
            case '\u00fa' -> '\u00da'; // u aguda -> U aguda
            case '\u00fc' -> '\u00dc'; // u dieresis -> U dieresis
            case '\u00f1' -> '\u00d1'; // n tilde -> N tilde
            default -> c;
        };
    }

    private static char aMinusculaManual(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (char) (c + ('a' - 'A'));
        }
        return switch (c) {
            case '\u00c1' -> '\u00e1'; // A aguda -> a aguda
            case '\u00c9' -> '\u00e9'; // E aguda -> e aguda
            case '\u00cd' -> '\u00ed'; // I aguda -> i aguda
            case '\u00d3' -> '\u00f3'; // O aguda -> o aguda
            case '\u00da' -> '\u00fa'; // U aguda -> u aguda
            case '\u00dc' -> '\u00fc'; // U dieresis -> u dieresis
            case '\u00d1' -> '\u00f1'; // N tilde -> n tilde
            default -> c;
        };
    }

    private static void ejecutarPruebasRapidas() {
        String[] casos = {
                "hola mundo desde java",
                "JAVA   con   espacios",
                "\u00e1lvaro \u00f1\u00edguez-p\u00e9rez",
                "TEXTO EN MAYUSCULAS",
                ""
        };

        for (String caso : casos) {
            System.out.printf("%-28s -> %s%n", "\"" + caso + "\"", capitalizarPalabras(caso));
        }
    }
}