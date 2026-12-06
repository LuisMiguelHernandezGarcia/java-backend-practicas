/*
 * Crea un programa que cuente cuantas veces se repite cada palabra
 * y que muestre el recuento final de todas ellas.
 * - Los signos de puntuación no forman parte de la palabra.
 * - Una palabra es la misma aunque aparezca en mayúsculas y minúsculas.
 * - No se pueden utilizar funciones propias del lenguaje que
 *   lo resuelvan automáticamente.
 */

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ContandoPalabras {

    public static void main(String[] args) {
        String texto;
        try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
            System.out.print("Ingresa el texto: ");
            texto = scanner.nextLine();
        }

        contarPalabras(texto);
    }

    public static void contarPalabras(String texto) {
        List<String> palabrasUnicas = new ArrayList<>();
        List<Integer> conteos = new ArrayList<>();

        String textoNormalizado = normalizarTexto(texto);
        String palabraActual = "";

        for (int i = 0; i < textoNormalizado.length(); i++) {
            char c = textoNormalizado.charAt(i);

            if (esLetra(c)) {
                palabraActual += c;
            } else {
                if (!palabraActual.isEmpty()) {
                    registrarPalabra(palabraActual, palabrasUnicas, conteos);
                    palabraActual = "";
                }
            }
        }

        if (!palabraActual.isEmpty()) {
            registrarPalabra(palabraActual, palabrasUnicas, conteos);
        }

        System.out.println("\nRecuento final de palabras:");
        for (int i = 0; i < palabrasUnicas.size(); i++) {
            System.out.println("- \"" + palabrasUnicas.get(i) + "\": " + conteos.get(i)
                    + (conteos.get(i) == 1 ? " vez" : " veces"));
        }
    }

    private static String normalizarTexto(String texto) {
        String resultado = "";
        for (int i = 0; i < texto.length(); i++) {
            resultado += normalizarCaracter(texto.charAt(i));
        }
        return resultado;
    }

    private static char normalizarCaracter(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (char) (c + 32);
        }
        return switch (c) {
            case '\u00C1', '\u00E1' -> 'a';
            case '\u00C9', '\u00E9' -> 'e';
            case '\u00CD', '\u00ED' -> 'i';
            case '\u00D3', '\u00F3' -> 'o';
            case '\u00DA', '\u00FA', '\u00DC', '\u00FC' -> 'u';
            case '\u00D1' -> '\u00F1';
            default -> c;
        };
    }

    private static boolean esLetra(char c) {
        return (c >= 'a' && c <= 'z') || c == '\u00F1';
    }

    private static void registrarPalabra(String palabra, List<String> palabras, List<Integer> conteos) {
        int indiceEncontrado = -1;

        for (int i = 0; i < palabras.size(); i++) {
            if (sonIguales(palabras.get(i), palabra)) {
                indiceEncontrado = i;
                break;
            }
        }

        if (indiceEncontrado != -1) {
            conteos.set(indiceEncontrado, conteos.get(indiceEncontrado) + 1);
        } else {
            palabras.add(palabra);
            conteos.add(1);
        }
    }

    private static boolean sonIguales(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}