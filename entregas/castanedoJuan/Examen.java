import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;
        int[][] tablero = new int[filas][columnas];

        int filaCursor = 7;
        int columnaCursor = 15;
        int materialElegido = 0;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            limpiarPantalla();
            for (int fila = 0; fila < filas; fila++) {
                for (int columna = 0; columna < columnas; columna++) {
                    if (fila == filaCursor && columna == columnaCursor) {
                        System.out.print("<" + mosaicos[tablero[fila][columna]].charAt(1) + ">");
                    } else {
                        System.out.print(mosaicos[tablero[fila][columna]]);
                    }
                }
                System.out.println();
            }

            int[] cantidades = new int[mosaicos.length];
            for (int fila = 0; fila < filas; fila++) {
                for (int columna = 0; columna < columnas; columna++) {
                    cantidades[tablero[fila][columna]]++;
                }
            }

            System.out.println("Material elegido: " + materiales[materialElegido]);
            System.out.print("Casillas: ");
            for (int i = 0; i < materiales.length; i++) {
                if (i > 0) {
                    System.out.print(" | ");
                }
                System.out.print(materiales[i] + ": " + cantidades[i]);
            }
            System.out.println();
            System.out.print("Mover (W/A/S/D), elegir material (0-3), E para colocar; Q para salir: ");

            String entrada = scanner.nextLine().toLowerCase();
            if (entrada.isEmpty()) {
                continue;
            }
            switch (entrada.charAt(0)) {
                case 'w':
                    filaCursor = Math.max(0, filaCursor - 1);
                    break;
                case 's':
                    filaCursor = Math.min(filas - 1, filaCursor + 1);
                    break;
                case 'a':
                    columnaCursor = Math.max(0, columnaCursor - 1);
                    break;
                case 'd':
                    columnaCursor = Math.min(columnas - 1, columnaCursor + 1);
                    break;
                case '0':
                case '1':
                case '2':
                case '3':
                    materialElegido = entrada.charAt(0) - '0';
                    break;
                case 'e':
                    tablero[filaCursor][columnaCursor] = materialElegido;
                    break;
                case 'q':
                    System.out.println("\nint[][] mundo = {");
                    for (int fila = 0; fila < filas; fila++) {
                        System.out.print("    {");
                        for (int columna = 0; columna < columnas; columna++) {
                            if (columna > 0) {
                                System.out.print(", ");
                            }
                            System.out.print(tablero[fila][columna]);
                        }
                        System.out.print("}");
                        if (fila < filas - 1) {
                            System.out.print(",");
                        }
                        System.out.println();
                    }
                    System.out.println("};");
                    scanner.close();
                    return;
                default:
                    break;
            }
        }

    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
