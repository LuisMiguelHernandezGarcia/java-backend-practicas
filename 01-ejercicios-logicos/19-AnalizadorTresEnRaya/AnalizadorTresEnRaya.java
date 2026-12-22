/*
 * Crea una función que analice una matriz 3x3 compuesta por "X" y "O"
 * y retorne lo siguiente:
 * - "X" si han ganado las "X"
 * - "O" si han ganado los "O"
 * - "Empate" si ha habido un empate
 * - "Nulo" si la proporción de "X", de "O", o de la matriz no es correcta.
 *   O si han ganado los 2.
 * Nota: La matriz puede no estar totalmente cubierta.
 * Se podría representar con un vacío "", por ejemplo.
 */

import java.util.Scanner;

public class AnalizadorTresEnRaya {

    private static final int TAMANO = 3;

    private static final int[][] LINEAS_GANADORAS = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Filas
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columnas
            {0, 4, 8}, {2, 4, 6}             // Diagonales
    };

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                String opcion = scanner.nextLine().trim();

                switch (opcion) {
                    case "1" -> {
                        String[][] tablero = leerTablero(scanner);
                        String resultado = analizarTablero(tablero);
                        imprimirTablero(tablero);
                        System.out.println("Resultado: " + resultado);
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
        System.out.println("=== ANALIZADOR DE TRES EN RAYA (JAVA) ===");
        System.out.println("1. Analizar una matriz 3x3");
        System.out.println("2. Ejecutar ejemplos de prueba");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    private static String[][] leerTablero(Scanner scanner) {
        String[][] tablero = new String[TAMANO][TAMANO];
        System.out.println("Ingresa cada celda con X, O o vacio (Enter para \"\"):");

        for (int fila = 0; fila < TAMANO; fila++) {
            for (int col = 0; col < TAMANO; col++) {
                System.out.printf("Celda [%d][%d]: ", fila, col);
                String valor = scanner.nextLine().trim().toUpperCase();
                tablero[fila][col] = valor;
            }
        }
        return tablero;
    }

    public static String analizarTablero(String[][] tablero) {
        if (!esMatrizValida(tablero)) {
            return "Nulo";
        }

        int conteoX = 0;
        int conteoO = 0;
        int celdasOcupadas = 0;

        for (int fila = 0; fila < TAMANO; fila++) {
            for (int col = 0; col < TAMANO; col++) {
                String celda = tablero[fila][col];
                if ("X".equals(celda)) {
                    conteoX++;
                    celdasOcupadas++;
                } else if ("O".equals(celda)) {
                    conteoO++;
                    celdasOcupadas++;
                } else if ("".equals(celda)) {
                    // Casilla vacia permitida
                } else {
                    return "Nulo";
                }
            }
        }

        // Proporcion valida asumiendo que inicia X (misma cantidad o 1 X mas que O)
        if (conteoX < conteoO || (conteoX - conteoO) > 1) {
            return "Nulo";
        }

        boolean ganoX = hayGanador(tablero, "X");
        boolean ganoO = hayGanador(tablero, "O");

        if (ganoX && ganoO) {
            return "Nulo";
        }
        if (ganoX) {
            return "X";
        }
        if (ganoO) {
            return "O";
        }
        if (celdasOcupadas == TAMANO * TAMANO) {
            return "Empate";
        }

        return "Empate";
    }

    private static boolean esMatrizValida(String[][] tablero) {
        if (tablero == null || tablero.length != TAMANO) {
            return false;
        }
        for (String[] fila : tablero) {
            if (fila == null || fila.length != TAMANO) {
                return false;
            }
            for (String celda : fila) {
                if (celda == null) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean hayGanador(String[][] tablero, String jugador) {
        for (int[] linea : LINEAS_GANADORAS) {
            String c1 = tablero[linea[0] / TAMANO][linea[0] % TAMANO];
            String c2 = tablero[linea[1] / TAMANO][linea[1] % TAMANO];
            String c3 = tablero[linea[2] / TAMANO][linea[2] % TAMANO];

            if (jugador.equals(c1) && jugador.equals(c2) && jugador.equals(c3)) {
                return true;
            }
        }
        return false;
    }

    private static void imprimirTablero(String[][] tablero) {
        System.out.println("Tablero:");
        for (int fila = 0; fila < TAMANO; fila++) {
            System.out.printf(" %s | %s | %s%n",
                    formatoCelda(tablero[fila][0]),
                    formatoCelda(tablero[fila][1]),
                    formatoCelda(tablero[fila][2]));
            if (fila < TAMANO - 1) {
                System.out.println("---+---+---");
            }
        }
    }

    private static String formatoCelda(String celda) {
        return (celda == null || celda.isEmpty()) ? " " : celda;
    }

    private static void ejecutarPruebasRapidas() {
        String[][][] casos = {
                {
                        {"X", "O", ""},
                        {"O", "X", ""},
                        {"", "", "X"}
                },
                {
                        {"X", "X", "X"},
                        {"O", "O", ""},
                        {"", "", ""}
                },
                {
                        {"X", "O", "X"},
                        {"X", "O", "O"},
                        {"O", "X", "X"}
                },
                {
                        {"X", "X", "X"},
                        {"O", "O", "O"},
                        {"", "", ""}
                },
                {
                        {"X", "X", "X"},
                        {"X", "X", "X"},
                        {"X", "X", "X"}
                }
        };

        for (int i = 0; i < casos.length; i++) {
            System.out.printf("Caso %d -> %s%n", i + 1, analizarTablero(casos[i]));
        }
    }
}