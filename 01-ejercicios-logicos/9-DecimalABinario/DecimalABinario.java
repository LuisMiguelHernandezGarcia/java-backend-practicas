/*
 * Crea un programa se encargue de transformar un número
 * decimal a binario sin utilizar funciones propias del lenguaje que lo hagan directamente.
 */
import java.util.Scanner;

public class DecimalABinario {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Ingresa un número decimal entero positivo: ");
            int decimal = scanner.nextInt();
            
            if (decimal < 0) {
                System.out.println("Por favor, ingresa un número mayor o igual a 0.");
            } else if (decimal == 0) {
                System.out.println("El número en binario es: 0");
            } else {
                String binario = convertirABinario(decimal);
                System.out.println("El número en binario es: " + binario);
            }
        }
    }

    public static String convertirABinario(int numero) {
        StringBuilder binario = new StringBuilder();

        while (numero > 0) {
            int residuo = numero % 2; 
            binario.insert(0, residuo); 
            numero = numero / 2; 
        }

        return binario.toString();
    }
}