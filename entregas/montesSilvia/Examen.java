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

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

     Scanner teclado = new Scanner(System.in);

        int turno = 0;
        int capturadas = 0;
        boolean abandonada = false;

        
        int[][] bocas = buscarBocas(mundo);
          while (capturadas < gallinas.length && !abandonada) {

            limpiarPantalla();

            dibujarMundo(mundo, mosaicos, gallinas,
                         filaCampesino, columnaCampesino);

            mostrarEstado(turno, capturadas);

            char tecla = leerTecla(teclado);

            if (tecla == 'Q') {

                abandonada = true;

            } else {
                 int[] posicion = moverCampesino(
                    mundo, filaCampesino,
                    columnaCampesino, tecla
                );

                filaCampesino = posicion[0];
                columnaCampesino = posicion[1];
                 capturadas += capturarGallina(
                    gallinas, filaCampesino, columnaCampesino
                );
                turno++;
            }
        }
        limpiarPantalla();

        dibujarMundo(mundo, mosaicos, gallinas,
                     filaCampesino, columnaCampesino);

        mostrarEstado(turno, capturadas);

        mostrarResultado(capturadas, turno);

        teclado.close();
    }
     static int[][] buscarBocas(int[][] mundo) {

        int[][] bocas = new int[2][2];
        int contador = 0;

        for (int i = 0; i < mundo.length; i++) {

            for (int j = 0; j < mundo[i].length; j++) {

                if (mundo[i][j] == 4) {

                    bocas[contador][0] = i;
                    bocas[contador][1] = j;

                    contador++;
                }
            }
        }

        return bocas;
    }

    static void limpiarPantalla() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
     static void dibujarMundo(int[][] mundo,
                             String[] mosaicos,
                             int[][] gallinas,
                             int filaCampesino,
                             int columnaCampesino) {

        for (int i = 0; i < mundo.length; i++) {

            for (int j = 0; j < mundo[i].length; j++) {

                if (i == filaCampesino &&
                    j == columnaCampesino) {

                    System.out.print("_O_");

                } else if (hayGallina(gallinas, i, j)) {

                    System.out.print(" G ");

                } else {

                    System.out.print(mosaicos[mundo[i][j]]);
                }
            }

            System.out.println();
        }
    }
     static void mostrarEstado(int turno, int capturadas) {

        System.out.println(
            "Turno " + turno +
            " | Gallinas capturadas: " + capturadas + "/5"
        );
    }

    static char leerTecla(Scanner teclado) {

        System.out.print("WASD (Q para salir) > ");

        String entrada = teclado.nextLine().toUpperCase();

        if (entrada.length() == 1) {

            return entrada.charAt(0);
        }

        return ' ';
    }
     static int[] moverCampesino(int[][] mundo,
                                int filaCampesino,
                                int columnaCampesino,
                                char tecla) {

        int nuevaFila = filaCampesino;
        int nuevaColumna = columnaCampesino;

        switch (tecla) {

            case 'W':
                nuevaFila--;
                break;

            case 'S':
                nuevaFila++;
                break;

            case 'A':
                nuevaColumna--;
                break;

            case 'D':
                nuevaColumna++;
                break;
        }

        if (dentroDelMundo(mundo, nuevaFila, nuevaColumna)) {

            int terreno = mundo[nuevaFila][nuevaColumna];
            if (terreno == 0 || terreno == 4) {

                filaCampesino = nuevaFila;
                columnaCampesino = nuevaColumna;
            }
        }

        return new int[] {filaCampesino, columnaCampesino};
    }
    static int capturarGallina(int[][] gallinas,
                               int filaCampesino,
                               int columnaCampesino) {

        for (int i = 0; i < gallinas.length; i++) {

            if (gallinas[i][0] == filaCampesino &&
                gallinas[i][1] == columnaCampesino) {

                
                gallinas[i][0] = -1;
                gallinas[i][1] = -1;

                return 1;
            }
        }

        return 0;
    }
     static void moverGallinas(int[][] mundo,
                              int[][] gallinas,
                              int filaCampesino,
                              int columnaCampesino,
                              int[][] bocas) {

        for (int i = 0; i < gallinas.length; i++) {
            if (gallinas[i][0] != -1) {

                int nuevaFila = gallinas[i][0];
                int nuevaColumna = gallinas[i][1];

                int direccion = (int) (Math.random() * 5);

                switch (direccion) {

                    case 0:
                        nuevaFila--;
                        break;

                    case 1:
                        nuevaFila++;
                        break;

                    case 2:
                        nuevaColumna--;
                        break;

                    case 3:
                        nuevaColumna++;
                        break;

                    case 4:
                        break;
                }

                if (direccion != 4 &&
                    puedeMoverGallina(
                        mundo, gallinas,
                        nuevaFila, nuevaColumna,
                        filaCampesino, columnaCampesino
                    )) {

                    gallinas[i][0] = nuevaFila;
                    gallinas[i][1] = nuevaColumna;
                      if (mundo[nuevaFila][nuevaColumna] == 4) {

                        usarTobogan(
                            mundo, gallinas, i, bocas,
                            filaCampesino, columnaCampesino
                        );
                    }
                }
            }
        }
    }
     static void mostrarResultado(int capturadas, int turno) {

        if (capturadas == 5) {

            System.out.println(
                "Todas las gallinas capturadas en " +
                turno + " turnos"
            );

        } else {

            System.out.println("Partida abandonada");
        }
    }
    static boolean hayGallina(int[][] gallinas,
                               int fila,
                               int columna) {

        for (int i = 0; i < gallinas.length; i++) {

            if (gallinas[i][0] == fila &&
                gallinas[i][1] == columna) {

                return true;
            }
        }

        return false;
    }
      static boolean dentroDelMundo(int[][] mundo,
                                  int fila,
                                  int columna) {

        return fila >= 0 &&
               fila < mundo.length &&
               columna >= 0 &&
               columna < mundo[fila].length;
    }



 static boolean puedeMoverGallina(int[][] mundo,
                                      int[][] gallinas,
                                      int fila,
                                      int columna,
                                      int filaCampesino,
                                      int columnaCampesino) {

        if (!dentroDelMundo(mundo, fila, columna)) {

            return false;
        }

        int terreno = mundo[fila][columna];
         if (terreno == 1 || terreno == 2) {

            return false;
        }
        if (fila == filaCampesino &&
            columna == columnaCampesino) {

            return false;
        }
         if (hayGallina(gallinas, fila, columna)) {

            return false;
        }

        return true;
    }

      static void usarTobogan(int[][] mundo,
                            int[][] gallinas,
                            int indiceGallina,
                            int[][] bocas,
                            int filaCampesino,
                            int columnaCampesino) {

        int fila = gallinas[indiceGallina][0];
        int columna = gallinas[indiceGallina][1];

        int filaSalida;
        int columnaSalida;
        if (fila == bocas[0][0] &&
            columna == bocas[0][1]) {

            filaSalida = bocas[1][0];
            columnaSalida = bocas[1][1];

        } else {

            filaSalida = bocas[0][0];
            columnaSalida = bocas[0][1];
        }

       
        if (puedeMoverGallina(
                mundo, gallinas,
                filaSalida, columnaSalida,
                filaCampesino, columnaCampesino
            )) {

            gallinas[indiceGallina][0] = filaSalida;
            gallinas[indiceGallina][1] = columnaSalida;
        }
    }
}



        
































