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
    }

    /** Recibe mapa y suelo; llena todas las casillas con ese carácter. */
    static void inicializarMapa(char[][] mapa, char suelo) {
        for (int fila = 0; fila < mapa.length; fila++) {
            for (int columna = 0; columna < mapa[fila].length; columna++) {
                mapa[fila][columna] = suelo;
            }
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
