import java.util.Scanner;

/*
 * Crea un programa que invierta el orden de una cadena de texto
 * sin usar funciones propias del lenguaje que lo hagan de forma automática.
 * - Si le pasamos "Hola mundo" nos retornaría "odnum aloH"
 */

public class InvirtiendoCadenas{
    public static void main (String[] grs){
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                String[] cadena = new String[1];
                System.out.println("Ingrese la cadena a Invertir o escriba salir para terminar el programa");
                cadena[0] = scanner.nextLine().trim();
                if (cadena[0].equalsIgnoreCase("salir")) {
                    System.out.println("Programa finalizado.");
                    break;
                }
                System.out.println("La cadena original es: " + cadena[0] + " la cadena invertida es: " + conversion (cadena));
                System.out.print("\nPresiona ENTER para continuar...");
                scanner.nextLine();
                System.out.println();
            }
        }       
    }

    public static String conversion (String[] cadena){
        String cadenainv = "";
        for (int i = cadena[0].length() - 1; i >= 0; i--) {
            cadenainv = cadenainv + cadena[0].charAt(i);
        }
        return cadenainv;
    }
} 