import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        String[][] tablero = new String[filas][columnas];
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                tablero[fila][columna] = mosaicos[0];
            }
        }

        Scanner entrada = new Scanner(System.in);
        boolean continuar = true;
        while (continuar) {
            limpiarPantalla();
            System.out.println("Mover: W/A/S/D | Poner: 1 pared, 2 agua, 3 árbol | Q salir");
            System.out.println("Cursor: (" + filaCursor + ", " + columnaCursor + ")");
            for (int fila = 0; fila < filas; fila++) {
                for (int columna = 0; columna < columnas; columna++) {
                    System.out.print(fila == filaCursor && columna == columnaCursor
                            ? " X " : tablero[fila][columna]);
                }
                System.out.println();
            }

            String accion = entrada.nextLine().toLowerCase();
            switch (accion) {
                case "w":
                    if (filaCursor > 0) filaCursor--;
                    break;
                case "s":
                    if (filaCursor < filas - 1) filaCursor++;
                    break;
                case "a":
                    if (columnaCursor > 0) columnaCursor--;
                    break;
                case "d":
                    if (columnaCursor < columnas - 1) columnaCursor++;
                    break;
                case "1":
                    tablero[filaCursor][columnaCursor] = mosaicos[1];
                    break;
                case "2":
                    tablero[filaCursor][columnaCursor] = mosaicos[2];
                    break;
                case "3":
                    tablero[filaCursor][columnaCursor] = mosaicos[3];
                    break;
                case "q":
                    continuar = false;
                    break;
                default:
                    System.out.println("Acción no válida. Pulsa Intro para continuar.");
                    entrada.nextLine();
            }
        }
        entrada.close();

    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        
    }
}
