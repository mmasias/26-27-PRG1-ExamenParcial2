import java.util.Scanner;

public class Examen {
    /**
     * Prepara los datos e inicializa el mapa; en cada turno muestra el mapa y
     * llama a colocarMaterial o moverCursor según la orden, hasta recibir q.
     *
     * @param args argumentos de inicio, no utilizados
     */
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };
        char[] caracteres = { '.', '#', '~', 'Y' };

        int filas = 15;
        int columnas = 30;
        int[] cursor = { 7, 15 };
        int materialSeleccionado = 0;
        Scanner entrada = new Scanner(System.in);
        String orden = "";

        char[][] mapa = new char[filas][columnas];
        inicializarMapa(mapa, caracteres[0]);

        while (!orden.equals("q")) {
            mostrarMapa(mapa, caracteres, mosaicos, cursor[0], cursor[1]);
            System.out.println("Material: " + materiales[materialSeleccionado]);
            if (mapa[cursor[0]][cursor[1]] == caracteres[2]) {
                System.out.println("Splash! Te has mojado!");
            }
            System.out.println("Mover: w/a/s/d | Material: 1-4 | Colocar: p | Salir: q");
            orden = entrada.nextLine();
            if (orden.length() > 0) {
                char tecla = orden.charAt(0);
                if (tecla == '1') {
                    materialSeleccionado = 0;
                } else if (tecla == '2') {
                    materialSeleccionado = 1;
                } else if (tecla == '3') {
                    materialSeleccionado = 2;
                } else if (tecla == '4') {
                    materialSeleccionado = 3;
                } else if (tecla == 'p') {
                    colocarMaterial(mapa, cursor, caracteres[materialSeleccionado]);
                } else {
                    moverCursor(tecla, cursor, filas, columnas, mapa);
                }
            }
        }

        entrada.close();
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
                int indice = 0;
                while (indice < caracteres.length
                        && mapa[fila][columna] != caracteres[indice]) {
                    indice++;
                }
                if (indice < mosaicos.length
                        && fila == filaCursor && columna == columnaCursor) {
                    System.out.print("<" + caracteres[indice] + ">");
                } else if (indice < mosaicos.length) {
                    System.out.print(mosaicos[indice]);
                } else {
                    System.out.print(" ? ");
                }
            }
            System.out.println();
        }
    }

    /** Mueve el cursor dentro de los límites y evita paredes y árboles. */
    static void moverCursor(char tecla, int[] cursor, int filas, int columnas, char[][] mapa) {
        if (tecla == 'w' && cursor[0] > 0
                && !esSolido(mapa[cursor[0] - 1][cursor[1]])) {
            cursor[0]--;
        } else if (tecla == 's' && cursor[0] < filas - 1
                && !esSolido(mapa[cursor[0] + 1][cursor[1]])) {
            cursor[0]++;
        } else if (tecla == 'a' && cursor[1] > 0
                && !esSolido(mapa[cursor[0]][cursor[1] - 1])) {
            cursor[1]--;
        } else if (tecla == 'd' && cursor[1] < columnas - 1
                && !esSolido(mapa[cursor[0]][cursor[1] + 1])) {
            cursor[1]++;
        }
    }

    /** Devuelve true si el material bloquea el movimiento. */
    static boolean esSolido(char material) {
        return material == '#' || material == 'Y';
    }

    /** Recibe mapa, cursor y material; reemplaza la casilla actual por ese material. */
    static void colocarMaterial(char[][] mapa, int[] cursor, char material) {
        mapa[cursor[0]][cursor[1]] = material;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
