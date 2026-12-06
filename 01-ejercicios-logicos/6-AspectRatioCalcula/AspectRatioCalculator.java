import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Scanner;
import javax.imageio.ImageIO;

public class AspectRatioCalculator {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("Ingresa la URL de la imagen (o escribe 'salir' para terminar): ");
                String entrada = scanner.nextLine().trim();
                
                if (entrada.equalsIgnoreCase("salir")) {
                    System.out.println("Programa finalizado.");
                    break;
                }
                
                if (!entrada.isEmpty()) {
                    calcularAspectRatio(entrada);
                }
                
                System.out.print("\nPresiona ENTER para continuar...");
                scanner.nextLine();
                System.out.println();
            }
        }
    }

    public static void calcularAspectRatio(String urlString) {
        try {
            URL url = new URI(urlString).toURL();
            BufferedImage imagen = ImageIO.read(url);

            if (imagen == null) {
                System.out.println("No se pudo leer la imagen. Verifica que la URL apunte a un formato válido.");
                return;
            }

            int ancho = imagen.getWidth();
            int alto = imagen.getHeight();

            int mcd = calcularMCD(ancho, alto);

            int ratioAncho = ancho / mcd;
            int ratioAlto = alto / mcd;

            System.out.println("Dimensiones: " + ancho + " x " + alto + " px");
            System.out.println("Aspect Ratio: " + ratioAncho + ":" + ratioAlto);

        } catch (IOException | URISyntaxException e) {
            System.out.println("Error al procesar la URL: " + e.getMessage());
        }
    }

    private static int calcularMCD(int a, int b) {
        while (b != 0) {
            int temporal = b;
            b = a % b;
            a = temporal;
        }
        return a;
    }
}