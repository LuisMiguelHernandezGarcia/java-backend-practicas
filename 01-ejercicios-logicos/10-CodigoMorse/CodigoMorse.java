/*
 * Crea un programa que sea capaz de transformar texto natural a código
 * morse y viceversa.
 * - Debe detectar automáticamente de qué tipo se trata y realizar
 *   la conversión.
 * - En morse se soporta raya "—", punto ".", un espacio " " entre letras
 *   o símbolos y dos espacios entre palabras "  ".
 * - El alfabeto morse soportado será el mostrado en
 *   https://es.wikipedia.org/wiki/Código_morse.
 * 
 *  javac -encoding UTF-8 .\CodigoMorse.java
 *  [Console]::OutputEncoding = [System.Text.Encoding]::UTF8
 *  [Console]::InputEncoding = [System.Text.Encoding]::UTF8
 *  java CodigoMorse
*/
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CodigoMorse {
    private static final Map<Character, String> TEXTO_A_MORSE = new HashMap<>();
    private static final Map<String, Character> MORSE_A_TEXTO = new HashMap<>();

    static {
        registrar("A", ".—");
        registrar("B", "—...");
        registrar("C", "—.—.");
        registrar("D", "—..");
        registrar("E", ".");
        registrar("F", "..—.");
        registrar("G", "——.");
        registrar("H", "....");
        registrar("I", "..");
        registrar("J", ".———");
        registrar("K", "—.—");
        registrar("L", ".—..");
        registrar("M", "——");
        registrar("N", "—.");
        registrar("O", "———");
        registrar("P", ".——.");
        registrar("Q", "——.—");
        registrar("R", ".—.");
        registrar("S", "...");
        registrar("T", "—");
        registrar("U", "..—");
        registrar("V", "...—");
        registrar("W", ".——");
        registrar("X", "—..—");
        registrar("Y", "—.——");
        registrar("Z", "——..");
        registrar("0", "—————");
        registrar("1", ".————");
        registrar("2", "..———");
        registrar("3", "...——");
        registrar("4", "....—");
        registrar("5", ".....");
        registrar("6", "—....");
        registrar("7", "——...");
        registrar("8", "———..");
        registrar("9", "————.");
        registrar(".", ".—.—.—");
        registrar(",", "——..——");
        registrar("?", "..——..");
        registrar("'", ".————.");
        registrar("!", "—.—.——");
        registrar("/", "—..—.");
        registrar("(", "—.——.");
        registrar(")", "—.——.—");
        registrar("&", ".—...");
        registrar(":", "———...");
        registrar(";", "—.—.—.");
        registrar("=", "—...—");
        registrar("+", ".—.—.");
        registrar("-", "—....—");
        registrar("_", "..——.—");
        registrar("\"", ".—..—.");
        registrar("$", "...—..—");
        registrar("@", ".——.—.");
    }

    private static void registrar(String caracter, String morse) {
        char c = caracter.charAt(0);
        TEXTO_A_MORSE.put(c, morse);
        MORSE_A_TEXTO.put(morse, c);
    }

    public static boolean esCodigoMorse(String entrada) {
        if (entrada == null || entrada.isBlank()) {
            return false;
        }
        String sinEspacios = entrada.replace(" ", "");
        if (sinEspacios.isEmpty()) {
            return false;
        }
        for (int i = 0; i < sinEspacios.length(); i++) {
            char c = sinEspacios.charAt(i);
            if (c != '.' && c != '—') {
                return false;
            }
        }
        return true;
    }

    public static String traducir(String entrada) {
        if (esCodigoMorse(entrada)) {
            return morseATexto(entrada);
        }
        return textoAMorse(entrada);
    }

    public static String textoAMorse(String texto) {
        String normalizado = texto.toUpperCase().trim();
        StringBuilder resultado = new StringBuilder();
        String[] palabras = normalizado.split("\\s+");

        for (int i = 0; i < palabras.length; i++) {
            String palabra = palabras[i];
            for (int j = 0; j < palabra.length(); j++) {
                char c = palabra.charAt(j);
                String codigo = TEXTO_A_MORSE.get(c);
                if (codigo != null) {
                    if (resultado.length() > 0 && resultado.charAt(resultado.length() - 1) != ' ') {
                        resultado.append(" ");
                    }
                    resultado.append(codigo);
                }
            }
            if (i < palabras.length - 1) {
                resultado.append("  ");
            }
        }

        return resultado.toString().trim();
    }

    public static String morseATexto(String morse) {
        StringBuilder resultado = new StringBuilder();
        String[] palabras = morse.trim().split("  ");

        for (int i = 0; i < palabras.length; i++) {
            String[] simbolos = palabras[i].trim().split(" ");
            for (String simbolo : simbolos) {
                if (!simbolo.isEmpty()) {
                    Character c = MORSE_A_TEXTO.get(simbolo);
                    if (c != null) {
                        resultado.append(c);
                    }
                }
            }
            if (i < palabras.length - 1) {
                resultado.append(" ");
            }
        }

        return resultado.toString();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String entrada = scanner.nextLine();
            System.out.println(traducir(entrada));
        }
    }
}