import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;
        boolean EstaModificando = true;
        do{
            DibujarMundo();
            MoverCursor();
        }while(EstaModificando);
        DibujarMundo();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    static void MoverCursor(){

    }
    static void DibujarMundo(){

    }
}
