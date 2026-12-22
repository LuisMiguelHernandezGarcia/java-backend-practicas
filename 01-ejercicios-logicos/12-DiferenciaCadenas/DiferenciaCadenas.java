/*
 * Crea una función que reciba dos cadenas como parámetro (str1, str2)
 * e imprima otras dos cadenas como salida (out1, out2).
 * - out1 contendrá todos los caracteres presentes en la str1 pero NO
 *   estén presentes en str2.
 * - out2 contendrá todos los caracteres presentes en la str2 pero NO
 *   estén presentes en str1.
 */

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class DiferenciaCadenas {

    public record ResultadoDiferencia(String out1, String out2) { }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        System.out.print("Ingresa la primera cadena (str1): ");
                        String str1 = scanner.nextLine();
                        System.out.print("Ingresa la segunda cadena (str2): ");
                        String str2 = scanner.nextLine();
                        imprimirDiferencias(str1, str2);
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
        System.out.println("=== DIFERENCIA DE CARACTERES ENTRE CADENAS (JAVA) ===");
        System.out.println("1. Comparar dos cadenas");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    public static void imprimirDiferencias(String str1, String str2) {
        ResultadoDiferencia resultado = calcularDiferencias(str1, str2);
        System.out.println("out1 (en str1 pero no en str2): " + resultado.out1());
        System.out.println("out2 (en str2 pero no en str1): " + resultado.out2());
    }

    public static ResultadoDiferencia calcularDiferencias(String str1, String str2) {
        String base1 = str1 == null ? "" : str1;
        String base2 = str2 == null ? "" : str2;

        Set<Character> conjunto1 = aConjuntoCaracteres(base1);
        Set<Character> conjunto2 = aConjuntoCaracteres(base2);

        String out1 = filtrarAusentes(conjunto1, conjunto2);
        String out2 = filtrarAusentes(conjunto2, conjunto1);

        return new ResultadoDiferencia(out1, out2);
    }

    private static Set<Character> aConjuntoCaracteres(String texto) {
        Set<Character> caracteres = new LinkedHashSet<>();
        for (char c : texto.toCharArray()) {
            caracteres.add(c);
        }
        return caracteres;
    }

    private static String filtrarAusentes(Set<Character> origen, Set<Character> excluir) {
        StringBuilder sb = new StringBuilder();
        for (char c : origen) {
            if (!excluir.contains(c)) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private static void ejecutarPruebasRapidas() {
        String[][] casos = {
                {"abcd", "cdef"},
                {"java", "kotlin"},
                {"hola mundo", "adios mundo"},
                {"aaa", "aaa"}
        };

        for (String[] caso : casos) {
            System.out.printf("str1=\"%s\", str2=\"%s\"%n", caso[0], caso[1]);
            imprimirDiferencias(caso[0], caso[1]);
        }
    }
}