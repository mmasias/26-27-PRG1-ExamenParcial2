
import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "arbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        int materialElegido = 0;

        char tecla = ' ';

        String[][] mundo = new String[filas][columnas];

        // Inicializar el mundo con suelo
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                mundo[i][j] = mosaicos[0];
            }
        }

        // Bucle principal del juego
        do {

            limpiarPantalla();

            // Mostrar el mundo y el jugador
            for (int i = 0; i < filas; i++) {

                for (int j = 0; j < columnas; j++) {

                    if (i == filaCursor && j == columnaCursor) {
                        System.out.print("<0>");
                    } else {
                        System.out.print(mundo[i][j]);
                    }

                }

                System.out.println();
            }

            System.out.println();
            System.out.println("Material seleccionado: "
                    + materiales[materialElegido]);

            System.out.print("Introduce una tecla: ");

            tecla = sc.next().toUpperCase().charAt(0);

            if (tecla == 'W') {

                if (filaCursor > 0) {
                    filaCursor--;
                }

            } else if (tecla == 'S') {

                if (filaCursor < filas - 1) {
                    filaCursor++;
                }

            } else if (tecla == 'A') {

                if (columnaCursor > 0) {
                    columnaCursor--;
                }

            } else if (tecla == 'D') {

                if (columnaCursor < columnas - 1) {
                    columnaCursor++;
                }

            }

            
            else if (tecla == '0') {

                materialElegido = 0;

            } else if (tecla == '1') {

                materialElegido = 1;

            } else if (tecla == '2') {

                materialElegido = 2;

            } else if (tecla == '3') {

                materialElegido = 3;

            }

            
            else if (tecla == 'E') {

                mundo[filaCursor][columnaCursor] =
                        mosaicos[materialElegido];

            }

        } while (tecla != 'Q');

        
        limpiarPantalla();

        System.out.println("=== CODIGO JAVA DEL MUNDO ===");
        System.out.println();

        System.out.println("String[][] mundo = {");

        for (int i = 0; i < filas; i++) {

            System.out.print("{");

            for (int j = 0; j < columnas; j++) {

                System.out.print("\"" + mundo[i][j] + "\"");

                if (j < columnas - 1) {
                    System.out.print(", ");
                }

            }

            System.out.print("}");

            if (i < filas - 1) {
                System.out.print(",");
            }

            System.out.println();
        }

        System.out.println("};");

        sc.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
