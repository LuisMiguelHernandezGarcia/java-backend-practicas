/*
* Escribe una función que calcule si un número dado es un número de Armstrong
* (o también llamado narcisista).
*/

import java.math.BigInteger;
import java.util.Scanner;

public class NumeroArmstrong {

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
                            long numero = Long.parseLong(entrada);
                            boolean resultado = esNumeroArmstrong(numero);
                            System.out.println(resultado
                                    ? "Resultado: " + numero + " ES un numero de Armstrong."
                                    : "Resultado: " + numero + " NO es un numero de Armstrong.");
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
        System.out.println("=== VERIFICADOR DE NUMERO DE ARMSTRONG (JAVA) ===");
        System.out.println("1. Evaluar un numero");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    public static boolean esNumeroArmstrong(long numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("Los numeros de Armstrong se evaluan sobre enteros no negativos.");
        }

        String digitos = Long.toString(numero);
        int potencia = digitos.length();

        BigInteger objetivo = BigInteger.valueOf(numero);
        BigInteger suma = BigInteger.ZERO;

        for (int i = 0; i < digitos.length(); i++) {
            int digito = Character.getNumericValue(digitos.charAt(i));
            suma = suma.add(BigInteger.valueOf(digito).pow(potencia));
        }

        return suma.equals(objetivo);
    }

    private static void ejecutarPruebasRapidas() {
        long[] casos = {0L, 1L, 153L, 370L, 371L, 407L, 9474L, 100L, 123L};

        for (long caso : casos) {
            System.out.printf("%-6d -> %s%n", caso, esNumeroArmstrong(caso) ? "ARMSTRONG" : "NO ARMSTRONG");
        }
    }
}