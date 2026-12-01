import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };
        char[] caracteres = { '.', '#', '~', 'Y' };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        char[][] mapa = new char[filas][columnas];
        inicializarMapa(mapa, caracteres[0]);
        mostrarMapa(mapa, caracteres, mosaicos, filaCursor, columnaCursor);
    }

    /** Recibe mapa y suelo; llena todas las casillas con ese carácter. */
    static void inicializarMapa(char[][] mapa, char suelo) {
        for (int fila = 0; fila < mapa.length; fila++) {
            for (int columna = 0; columna < mapa[fila].length; columna++) {
                mapa[fila][columna] = suelo;
            }
        }
    }

    /** Dibuja mapa con sus materiales y marca el cursor en fila y columna. */
    static void mostrarMapa(char[][] mapa, char[] caracteres, String[] mosaicos,
            int filaCursor, int columnaCursor) {
        limpiarPantalla();
        for (int fila = 0; fila < mapa.length; fila++) {
            for (int columna = 0; columna < mapa[fila].length; columna++) {
                if (fila == filaCursor && columna == columnaCursor) {
                    System.out.print(" @ ");
                } else {
                    int indice = 0;
                    while (indice < caracteres.length
                            && mapa[fila][columna] != caracteres[indice]) {
                        indice++;
                    }
                    if (indice < mosaicos.length) {
                        System.out.print(mosaicos[indice]);
                    } else {
                        System.out.print(" ? ");
                    }
                }
            }
            System.out.println();
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
