import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        int[][] mundo = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1 },
                { 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1 },
                { 1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        final String[] MOSAICOS = { " . ", "[#]", "^Y^", "~~~", "(U)" };
        final String PERSONAJE = "_O_";
        final String GALLINA = " G ";

        int filaCampesino = 7;
        int columnaCampesino = 11;

        boolean estaJugando = true;

        int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

        do {
            dibujarMapa(mundo, filaCampesino, columnaCampesino, MOSAICOS, PERSONAJE, gallinas);
            mover(filaCampesino, columnaCampesino, mundo, estaJugando);
        } while (estaJugando);

    }

    static void dibujarMapa(int[][] mundo, int filaCampesino, int columnaCampesino, String[] MOSAICOS, String PERSONAJE, int [][] gallinas) {

        limpiarPantalla();
        for (int fila = 0; fila < 14; fila++) {
            for (int columna = 0; columna < 22; columna++) {
                    if (fila == filaCampesino && columna == columnaCampesino) {
                    System.out.print(PERSONAJE);
                } else{
                    System.out.print(MOSAICOS[mundo[fila][columna]]);
                }
            }
            System.out.println();
        }
    }

    static void mover (int filaCampesino, int columnaCampesino, int[][] mundo, boolean estaJugando){
        Scanner scanner = new Scanner(System.in);
  
        int filaOriginal = filaCampesino;
        int columnaOriginal = columnaCampesino;
        System.out.print("WASD > ");
        String opcionDelUsuario = scanner.nextLine();

        if (opcionDelUsuario.equalsIgnoreCase("w")) {
            filaCampesino--;
        } else if (opcionDelUsuario.equalsIgnoreCase("a")) {
            columnaCampesino--;
        } else if (opcionDelUsuario.equalsIgnoreCase("s")) {
            filaCampesino++;
        } else if (opcionDelUsuario.equalsIgnoreCase("d")) {
            columnaCampesino++;
        } else if (opcionDelUsuario.equalsIgnoreCase("q")) {
            estaJugando = !estaJugando;
        }

        if (mundo[filaCampesino][columnaCampesino]%2!=0){
            filaCampesino = filaOriginal;
            columnaCampesino = columnaOriginal;
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}

/*  String GALLINA, int [][] gallinas

for (int i = 0, i < 4, i++){
    if (fila == gallinas[i][j] && columna ) {
        System.out.println(GALLINA);
    }
}*/