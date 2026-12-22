/*
 * Crea una función que calcule y retorne cuántos días hay entre dos cadenas
 * de texto que representen fechas.
 * - Una cadena de texto que representa una fecha tiene el formato "dd/MM/yyyy".
 * - La función recibirá dos String y retornará un Int.
 * - La diferencia en días será absoluta (no importa el orden de las fechas).
 * - Si una de las dos cadenas de texto no representa una fecha correcta se
 *   lanzará una excepción.
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class DiasEntreFechas {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter
            .ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        System.out.print("Ingresa la primera fecha (dd/MM/yyyy): ");
                        String fecha1 = scanner.nextLine().trim();
                        System.out.print("Ingresa la segunda fecha (dd/MM/yyyy): ");
                        String fecha2 = scanner.nextLine().trim();

                        try {
                            int dias = calcularDiasEntreFechas(fecha1, fecha2);
                            System.out.println("Diferencia en dias: " + dias);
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
        System.out.println("=== DIAS ENTRE FECHAS (JAVA) ===");
        System.out.println("1. Calcular dias entre dos fechas");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    public static int calcularDiasEntreFechas(String fecha1, String fecha2) {
        LocalDate inicio = parsearFechaEstricta(fecha1);
        LocalDate fin = parsearFechaEstricta(fecha2);

        long diferenciaAbsoluta = Math.abs(ChronoUnit.DAYS.between(inicio, fin));
        if (diferenciaAbsoluta > Integer.MAX_VALUE) {
            throw new ArithmeticException("La diferencia en dias excede el rango de int.");
        }

        return (int) diferenciaAbsoluta;
    }

    private static LocalDate parsearFechaEstricta(String fecha) {
        if (fecha == null || fecha.isBlank()) {
            throw new IllegalArgumentException("La fecha no puede ser nula o vacia.");
        }

        try {
            return LocalDate.parse(fecha.trim(), FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Fecha invalida (esperado dd/MM/yyyy): " + fecha, e);
        }
    }

    private static void ejecutarPruebasRapidas() {
        String[][] casos = {
                {"01/01/2026", "10/01/2026"},
                {"10/01/2026", "01/01/2026"},
                {"28/02/2024", "01/03/2024"},
                {"28/02/2025", "01/03/2025"},
                {"25/12/2026", "25/12/2026"}
        };

        for (String[] caso : casos) {
            int dias = calcularDiasEntreFechas(caso[0], caso[1]);
            System.out.printf("%s <-> %s => %d dias%n", caso[0], caso[1], dias);
        }
    }
}