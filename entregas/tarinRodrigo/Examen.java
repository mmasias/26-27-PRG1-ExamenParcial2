import java.util.Scanner;

public class Examen {

    static final String[] MOSAICOS = {" . ", "[#]", "~~~", "^Y^"};
    static final String[] MATERIALES = {"suelo", "pared", "agua", "árbol"};
    static final String[] TECLAS_MATERIALES = {"0", "1", "2", "3"};
    static final String CURSOR = "<0>";

    static final int NUMERO_FILAS = 15;
    static final int NUMERO_COLUMNAS = 30;
    static final int FILA_INICIAL = 7;
    static final int COLUMNA_INICIAL = 15;
    static final int MATERIAL_INICIAL = 0;

    static final int FILA = 0;
    static final int COLUMNA = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] mapa = new int[NUMERO_FILAS][NUMERO_COLUMNAS];
        int[] posicionCursor = {FILA_INICIAL, COLUMNA_INICIAL};
        int materialSeleccionado = MATERIAL_INICIAL;
        boolean estaEditando = true;

        do {
            limpiarPantalla();
            imprimirMapa(mapa, posicionCursor);
            imprimirContadorMateriales(mapa);
            imprimirInstrucciones(materialSeleccionado);

            String orden = scanner.nextLine();
            materialSeleccionado = elegirMaterial(materialSeleccionado, orden);
            colocarMaterial(mapa, posicionCursor, materialSeleccionado, orden);
            moverCursor(mapa, posicionCursor, orden);

            estaEditando = !orden.equalsIgnoreCase("q");
        } while (estaEditando);

        limpiarPantalla();
        imprimirCodigoMapa(mapa);

        scanner.close();
    }

    private static void imprimirMapa(int[][] mapa, int[] posicionCursor) {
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
        System.out.println("-".repeat(mapa[0].length * MOSAICOS[0].length()));
    }

    private static void imprimirContadorMateriales(int[][] mapa) {
        int[] contadores = new int[MATERIALES.length];

        for (int fila = 0; fila < mapa.length; fila++) {
            for (int columna = 0; columna < mapa[fila].length; columna++) {
                int codigoMaterial = mapa[fila][columna];
                contadores[codigoMaterial]++;
            }
        }

        for (int indice = 0; indice < MATERIALES.length; indice++) {
            System.out.print(MATERIALES[indice] + ": " + contadores[indice]);
            if (indice < MATERIALES.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }

    private static void imprimirInstrucciones(int materialSeleccionado) {
        System.out.println("Material: " + MATERIALES[materialSeleccionado]);
        System.out.println("WASD mover - 0-" + (MATERIALES.length - 1) + " material - E poner - Q salir");
    }

    private static int elegirMaterial(int materialActual, String orden) {
        int nuevoMaterial = materialActual;
        for (int indice = 0; indice < TECLAS_MATERIALES.length; indice++) {
            if (orden.equals(TECLAS_MATERIALES[indice])) {
                nuevoMaterial = indice;
            }
        }
        return nuevoMaterial;
    }

    private static void colocarMaterial(int[][] mapa, int[] posicionCursor, int materialSeleccionado, String orden) {
        if (orden.equalsIgnoreCase("e")) {
            mapa[posicionCursor[FILA]][posicionCursor[COLUMNA]] = materialSeleccionado;
        }
    }

    private static void moverCursor(int[][] mapa, int[] posicionCursor, String orden) {
        int nuevaFila = posicionCursor[FILA];
        int nuevaColumna = posicionCursor[COLUMNA];

        if (orden.equalsIgnoreCase("w")) {
            nuevaFila--;
        } else if (orden.equalsIgnoreCase("s")) {
            nuevaFila++;
        } else if (orden.equalsIgnoreCase("a")) {
            nuevaColumna--;
        } else if (orden.equalsIgnoreCase("d")) {
            nuevaColumna++;
        }

        if (estaDentroDelMapa(mapa, nuevaFila, nuevaColumna)) {
            posicionCursor[FILA] = nuevaFila;
            posicionCursor[COLUMNA] = nuevaColumna;
        }
    }

    private static boolean estaDentroDelMapa(int[][] mapa, int fila, int columna) {
        return fila >= 0 && fila < mapa.length && columna >= 0 && columna < mapa[fila].length;
    }

    private static void imprimirCodigoMapa(int[][] mapa) {
        System.out.println("int[][] mapa = {");

        for (int fila = 0; fila < mapa.length; fila++) {
            System.out.print("    {");
            for (int columna = 0; columna < mapa[fila].length; columna++) {
                System.out.print(mapa[fila][columna]);
                if (columna < mapa[fila].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print("}");
            if (fila < mapa.length - 1) {
                System.out.print(",");
            }
            System.out.println();
        }

        System.out.println("};");
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}