import java.util.Scanner;


public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;
        int materialesTotales= 450;

        int filaCursor = 7;
        int columnaCursor = 15;

        int [][] mundo = [filas],[columnas];
        int [][]posicionJugador = (filaCursor),(columnasCursor);

        string cursor;

        int suelo = 450;
        int pared =0;
        int agua =0;
        int arbol = 0;

        string tecla;


        boolean estaJugando = true;

        do { 
            
       

        System.out.println("Elige un material del 0-3");
        int eleccionMaterial= scanner.nextInt();

        for (int i =0; i< materiales.length; i++){

            System.out.println("Opciones"+  i + materiales[i]);
        
        }



        System.out.println("WASD Mover, 0-3 materiales, E poner, Q salir");

        for (int i=0; i<mundo[filas].length;i++){

            for (int i=0; i<mundo[filas[columnas].length;i++]){

                System.out.println(mundo[filas[columnas]]);

            }

        }

        for 


        while (estejugando){

            if (tecla = ignore.case W){

                columnaCursor= columnaCursor++;
                System.out.println(posicionJugador[filaCursor[cololumnaCursor]]);

            }

            if (tecla = ignore.case s){

                columnaCursor= columnaCursor--;
                System.out.println(posicionJugador[filaCursor[cololumnaCursor]]);

            }

            if (tecla = ignore.case a){

                filaCursor= filaCursor--;
                System.out.println(posicionJugador[filaCursor[cololumnaCursor]]);

            }
            if (tecla = ignore.case d){

                columnaCursor= columnaCursor++;
                System.out.println(posicionJugador[filaCursor[cololumnaCursor]]);

            }



        }



        } while (estaJugando);

        limpiarPantalla();


    }

    Static void imprimir ( mundo, mosaico,materiales){


    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
