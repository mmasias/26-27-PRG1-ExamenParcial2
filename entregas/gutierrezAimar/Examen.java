
import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

        String[] mosaicos = {" . ", "[#]", "~~~", "^Y^"};
        String[] materiales = {"suelo", "pared", "agua", "árbol"};

        int filas = 15;
        int columnas = 30;

        int[][] mundo = {
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2},
            {2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}
        };

        int filaCursor = 7;
        int columnaCursor = 15;
        String personaje = "_O_";
        boolean jugando = true;
        do {
            limpiarPantalla();

            for (int f = 0; f < filas; f++) {
                for (int c = 0; c < columnas; c++) {
                    if (f == filaCursor && c == columnaCursor) {
                        System.out.print(personaje);
                    } else {
                        System.out.print(mosaicos[mundo[f][c]]);
                    }
                }
                System.out.println();
            }
            System.out.println("-".repeat(columnas * 3));
            System.out.println("Posición: [" + filaCursor + ", " + columnaCursor + "] | Debajo: " + materiales[mundo[filaCursor][columnaCursor]]); // <-- 🔴 ÚNICA LÍNEA CAMBIADA
            System.out.print("WASD (mover) | E (poner agua) | Q (salir) -> ");
            String opcion = scanner.nextLine().trim();

            if (opcion.equalsIgnoreCase("w") && filaCursor > 0) {
                filaCursor--;
            } else if (opcion.equalsIgnoreCase("s") && filaCursor < filas - 1) {
                filaCursor++;
            } else if (opcion.equalsIgnoreCase("a") && columnaCursor > 0) {
                columnaCursor--;
            } else if (opcion.equalsIgnoreCase("d") && columnaCursor < columnas - 1) {
                columnaCursor++;
            } else if (opcion.equalsIgnoreCase("q")) {
                jugando = false;
            }
        } while (jugando);
        System.out.println("\nint[][] mundo = {");
        for (int f = 0; f < filas; f++) {
            System.out.print("        { ");
            for (int c = 0; c < columnas; c++) {
                System.out.print(mundo[f][c] + (c < columnas - 1 ? ", " : ""));
            }
            System.out.println(" }" + (f < filas - 1 ? "," : ""));
        }
        System.out.println("};");

        scanner.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
