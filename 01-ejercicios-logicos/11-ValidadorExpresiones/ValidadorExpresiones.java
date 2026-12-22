/*
 * Crea un programa que comprueba si los paréntesis, llaves y corchetes
 * de una expresión están equilibrados.
 * - Equilibrado significa que estos delimitadores se abren y cieran
 *   en orden y de forma correcta.
 * - Paréntesis, llaves y corchetes son igual de prioritarios.
 *   No hay uno más importante que otro.
 * - Expresión balanceada: { [ a * ( c + d ) ] - 5 }
 * - Expresión no balanceada: { a * ( c + d ) ] - 5 }
 */

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

public class ValidadorExpresiones {

    private static final Map<Character, Character> PARES_DELIMITADORES = Map.of(
            ')', '(',
            ']', '[',
            '}', '{'
    );

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        System.out.print("Ingresa la expresion a evaluar: ");
                        String expresion = scanner.nextLine();
                        boolean balanceada = estaBalanceada(expresion);
                        System.out.println(balanceada
                                ? "Resultado: Expresion balanceada."
                                : "Resultado: Expresion NO balanceada.");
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
        System.out.println("=== VALIDADOR DE EXPRESIONES (JAVA) ===");
        System.out.println("1. Evaluar una expresion");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    public static boolean estaBalanceada(String expresion) {
        if (expresion == null) {
            return false;
        }

        Deque<Character> pila = new ArrayDeque<>();

        for (char actual : expresion.toCharArray()) {
            if (actual == '(' || actual == '[' || actual == '{') {
                pila.push(actual);
            } else if (PARES_DELIMITADORES.containsKey(actual)) {
                if (pila.isEmpty() || !Objects.equals(pila.pop(), PARES_DELIMITADORES.get(actual))) {
                    return false;
                }
            }
        }

        return pila.isEmpty();
    }

    private static void ejecutarPruebasRapidas() {
        String[] casos = {
                "{ [ a * ( c + d ) ] - 5 }",
                "{ a * ( c + d ) ] - 5 }",
                "((()))",
                "([{}])",
                "({[})"
        };

        for (String caso : casos) {
            System.out.printf("%-30s -> %s%n", caso, estaBalanceada(caso) ? "BALANCEADA" : "NO BALANCEADA");
        }
    }
}