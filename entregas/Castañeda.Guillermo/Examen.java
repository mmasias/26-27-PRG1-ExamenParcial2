
import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

        int turno = 0;
        int gallinasCapturadas = 0;
        boolean jugando = true;

        int[][] mundo = {
                {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
                {1,0,0,0,0,0,0,0,0,0,2,2,0,0,0,0,0,0,0,0,0,1},
                {1,0,1,1,1,1,1,0,0,0,0,2,0,0,0,3,3,3,0,0,0,1},
                {1,0,1,4,0,0,1,0,0,0,0,0,0,0,3,3,3,3,3,0,0,1},
                {1,0,1,0,0,0,0,0,0,0,0,0,0,0,0,3,3,3,0,0,0,1},
                {1,0,1,1,1,0,1,0,0,2,0,0,0,0,0,0,0,0,0,0,0,1},
                {1,0,0,0,0,0,0,0,2,2,2,0,0,0,0,0,0,1,1,1,0,1},
                {1,2,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0,0,0,1,0,1},
                {1,2,2,0,0,3,3,0,0,0,0,0,0,1,1,0,0,0,0,1,0,1},
                {1,0,0,0,3,3,3,3,0,0,0,0,0,1,0,0,0,2,0,0,0,1},
                {1,0,0,0,0,3,3,0,0,0,2,0,0,1,0,0,2,2,2,0,0,1},
                {1,0,0,0,0,0,0,0,0,2,2,2,0,0,0,0,0,2,0,0,4,1},
                {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
                {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
        };

        String[] mosaicos = {" . ", "[#]", "^Y^", "~~~", "(U)"};

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = {
                {3, 4},
                {1, 19},
                {10, 2},
                {12, 15},
                {9, 15}
        };

        Scanner scanner = new Scanner(System.in);

        while (jugando) {

            mostrarMapa(mundo, filaCampesino, columnaCampesino, mosaicos, gallinas);

            System.out.print("Turno: " + turno);
            System.out.println(" | Gallinas capturadas: " + gallinasCapturadas + "/5");
            System.out.print("WASD (Q para salir) > ");

            String movimiento = scanner.nextLine().toUpperCase();

            if (movimiento.equals("W")) {
                if (filaCampesino > 0 && esTransitable(mundo[filaCampesino - 1][columnaCampesino])) {
                    filaCampesino--;
                }

            } else if (movimiento.equals("S")) {
                if (filaCampesino < mundo.length - 1 && esTransitable(mundo[filaCampesino + 1][columnaCampesino])) {
                    filaCampesino++;
                }

            } else if (movimiento.equals("A")) {
                if (columnaCampesino > 0 && esTransitable(mundo[filaCampesino][columnaCampesino - 1])) {
                    columnaCampesino--;
                }

            } else if (movimiento.equals("D")) {
                if (columnaCampesino < mundo[0].length - 1 && esTransitable(mundo[filaCampesino][columnaCampesino + 1])) {
                    columnaCampesino++;
                }

            } else if (movimiento.equals("Q")) {
                jugando = false;
                System.out.println("¡Gracias por jugar!");

            } else {
                System.out.println("Movimiento inválido. Intente nuevamente.");
                continue;
            }

            if (!jugando) {
                break;
            }

            for (int i = 0; i < gallinas.length; i++) {
                if (filaCampesino == gallinas[i][0] &&
                    columnaCampesino == gallinas[i][1]) {

                    gallinasCapturadas++;
                    gallinas[i][0] = -1;
                    gallinas[i][1] = -1;
                }
            }

            if (turno % 2 == 0) {

                for (int i = 0; i < gallinas.length; i++) {

                    if (gallinas[i][0] != -1) {

                        int direccion = (int) (Math.random() * 4);

                        int nuevaFila = gallinas[i][0];
                        int nuevaColumna = gallinas[i][1];

                        if (direccion == 0 && nuevaFila > 0 &&
                            esTransitable(mundo[nuevaFila - 1][nuevaColumna])) {
                            nuevaFila--;

                        } else if (direccion == 1 && nuevaFila < mundo.length - 1 && esTransitable(mundo[nuevaFila + 1][nuevaColumna])) {
                            nuevaFila++;

                        } else if (direccion == 2 && nuevaColumna > 0 && esTransitable(mundo[nuevaFila][nuevaColumna - 1])) {
                            nuevaColumna--;

                        } else if (direccion == 3 && nuevaColumna < mundo[0].length - 1 && esTransitable(mundo[nuevaFila][nuevaColumna + 1])) {
                            nuevaColumna++;
                        }

                        gallinas[i][0] = nuevaFila;
                        gallinas[i][1] = nuevaColumna;
                    }
                }
            }

            turno++;

            if (gallinasCapturadas == 5) {
                jugando = false;
                System.out.println("¡Felicidades! Has capturado todas las gallinas en " + turno + " turnos.");
            }
        }

        mostrarMapa(mundo, filaCampesino, columnaCampesino, mosaicos, gallinas);

        scanner.close();
    }

    static boolean esTransitable(int casilla) {
        return casilla == 0 || casilla == 4;
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void mostrarMapa(int[][] mundo, int filaCampesino, int columnaCampesino, String[] mosaicos, int[][] gallinas) {

        limpiarPantalla();

        for (int i = 0; i < mundo.length; i++) {

            for (int j = 0; j < mundo[i].length; j++) {

                if (i == filaCampesino && j == columnaCampesino) {
                    System.out.print(" _0_ ");

                } else {

                    boolean esGallina = false;

                    for (int k = 0; k < gallinas.length; k++) {

                        if (i == gallinas[k][0] &&
                            j == gallinas[k][1]) {

                            System.out.print(" G ");
                            esGallina = true;
                            break;
                        }
                    }

                    if (!esGallina) {
                        System.out.print(mosaicos[mundo[i][j]]);
                    }
                }
            }

            System.out.println();
        }
    }
}
