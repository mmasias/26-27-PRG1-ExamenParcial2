import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        int[][] mundo = new int[filas][columnas];

        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                mundo[i][j] = 0;
            }
        }

        
        System.out.println("Que material desea construir:");

        for (int i = 0; i < materiales.length; i++) {
            System.out.println(i + " - " + materiales[i]);
        }

        int material = scanner.nextInt();

        if (material < 0 || material >= materiales.length) {
            System.out.println("Material no válido");
            scanner.close();
            return;
        }

        System.out.println("El material elegido es: " + materiales[material]);

        
        char movimiento;

        do {
            limpiarPantalla();

            
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {

                    if (i == filaCursor && j == columnaCursor) {
                        System.out.print("<0>");
                    } else {
                        System.out.print(mosaicos[mundo[i][j]]);
                    }
                }
                System.out.println();
            }

            System.out.println("Mover cursor: W A S D");
            System.out.println("Q para salir");
            System.out.print("Movimiento: ");

            movimiento = scanner.next().toLowerCase().charAt(0);

            
            switch (movimiento) {

                case 'w':
                    if (filaCursor > 0) {
                        filaCursor--;
                    }
                    break;

                case 's':
                    if (filaCursor < filas - 1) {
                        filaCursor++;
                    }
                    break;

                case 'a':
                    if (columnaCursor > 0) {
                        columnaCursor--;
                    }
                    break;

                case 'd':
                    if (columnaCursor < columnas - 1) {
                        columnaCursor++;
                    }
                    break;
            }

        } while (movimiento != 'q');

        scanner.close();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
