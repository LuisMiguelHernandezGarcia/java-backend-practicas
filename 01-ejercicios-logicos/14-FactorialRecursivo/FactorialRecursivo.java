/*
 * Escribe una función que calcule y retorne el factorial de un número dado
 * de forma recursiva.
 */

import java.math.BigInteger;
import java.util.Scanner;

public class FactorialRecursivo {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        System.out.print("Ingresa un numero entero no negativo: ");
                        String entrada = scanner.nextLine().trim();
                        try {
                            int numero = Integer.parseInt(entrada);
                            BigInteger resultado = calcularFactorial(numero);
                            System.out.println("Factorial de " + numero + " = " + resultado);
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Debes ingresar un entero valido.");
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
        System.out.println("=== FACTORIAL RECURSIVO (JAVA) ===");
        System.out.println("1. Calcular factorial");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    public static BigInteger calcularFactorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("El factorial no esta definido para numeros negativos.");
        }
        if (n == 0 || n == 1) {
            return BigInteger.ONE;
        }
        return BigInteger.valueOf(n).multiply(calcularFactorial(n - 1));
    }

    private static void ejecutarPruebasRapidas() {
        int[] casos = {0, 1, 5, 10, 20, 30};

        for (int caso : casos) {
            System.out.printf("%2d! = %s%n", caso, calcularFactorial(caso));
        }
    }
}