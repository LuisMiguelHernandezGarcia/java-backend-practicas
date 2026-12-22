/*
 * Escribe una función que reciba un texto y retorne verdadero o
 * falso (Boolean) según sean o no palíndromos.
 * Un Palíndromo es una palabra o expresión que es igual si se lee
  * de izquierda a derecha que de derecha a izquierda.
 * NO se tienen en cuenta los espacios, signos de puntuación y tildes.
 * Ejemplo: Ana lleva al oso la avellana.
 */

import java.text.Normalizer;
import java.util.Scanner;
import java.util.regex.Pattern;

public class VerificadorPalindromo {

    private static final Pattern DIACRITICOS = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        System.out.print("Ingresa el texto a evaluar: ");
                        String texto = scanner.nextLine();
                        Boolean resultado = esPalindromo(texto);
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
        System.out.println("=== VERIFICADOR DE PALINDROMOS (JAVA) ===");
        System.out.println("1. Evaluar un texto");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    public static Boolean esPalindromo(String texto) {
        if (texto == null) {
            return false;
        }

        String limpio = normalizarTexto(texto);
        int izquierda = 0;
        int derecha = limpio.length() - 1;

        while (izquierda < derecha) {
            if (limpio.charAt(izquierda) != limpio.charAt(derecha)) {
                return false;
            }
            izquierda++;
            derecha--;
        }

        return true;
    }

    private static String normalizarTexto(String texto) {
        String sinTildes = Normalizer.normalize(texto, Normalizer.Form.NFD);
        sinTildes = DIACRITICOS.matcher(sinTildes).replaceAll("");
        return sinTildes.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    private static void ejecutarPruebasRapidas() {
        String[] casos = {
                "Ana lleva al oso la avellana.",
                "Reconocer",
                "A mamá Roma le aviva el amor a papá y a mamá",
                "No es palindromo",
                "Anita lava la tina"
        };

        for (String caso : casos) {
            System.out.printf("%-52s -> %s%n", caso, esPalindromo(caso));
        }
    }
}