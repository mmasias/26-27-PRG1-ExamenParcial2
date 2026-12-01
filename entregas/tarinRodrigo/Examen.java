import java.util.Scanner;

public class Examen {

    static final String[] MOSAICOS = {" . ", "[#]", "~~~", "^Y^"};
    static final String[] MATERIALES = {"suelo", "pared", "agua", "árbol"};
    static final String CURSOR = "<0>";

    static final int NUMERO_FILAS = 15;
    static final int NUMERO_COLUMNAS = 30;
    static final int FILA_INICIAL = 7;
    static final int COLUMNA_INICIAL = 15;

    static final int FILA = 0;
    static final int COLUMNA = 1;
    public static void main(String[] args) {

        int[][] mapa = new int[NUMERO_FILAS][NUMERO_COLUMNAS];
        int[] posicionCursor = {FILA_INICIAL, COLUMNA_INICIAL};

        imprimirMapa(mapa, posicionCursor);
    }

    private static void imprimirMapa(int[][] mapa, int[] posicionCursor) {
        String borde = "-".repeat(NUMERO_COLUMNAS * MOSAICOS[0].length());
        System.out.println(borde);

        for (int fila = 0; fila < mapa.length; fila++) {
            for (int columna = 0; columna < mapa[fila].length; columna++) {
                boolean hayCursor = fila == posicionCursor[FILA] && columna == posicionCursor[COLUMNA];
                String casilla = MOSAICOS[mapa[fila][columna]];
                if (hayCursor) {
                    casilla = CURSOR;
                }
                System.out.print(casilla);
            }
            System.out.println();
        }

        System.out.println(borde);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
