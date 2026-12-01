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
            MoverCursor(filaCursor,columnaCursor,filas,columnas);
        }while(EstaModificando);
        DibujarMundo();
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    static void MoverCursor(int filaCursor, int columnaCursor, int filas, int columnas){
        Scanner sc = new Scanner(System.in);
        boolean MoverCursor = true;
        do{
            System.out.println("Donde quieres mover el cursor : WASD - Para cambiar de material: E - Para dibujar el mundo: Q");
            String MovimientoCursor = sc.nextLine();
            if (MovimientoCursor.equalsIgnoreCase("w") && filaCursor + 1 < filas){
                filaCursor++;
            }else if(MovimientoCursor.equalsIgnoreCase("a") && columnaCursor - 1 < filas){
                columnaCursor--;
            }else if(MovimientoCursor.equalsIgnoreCase("s") && filaCursor - 1 < filas){
                filaCursor--;
            }else if(MovimientoCursor.equalsIgnoreCase("d") && columnaCursor + 1 < filas){
                columnaCursor++;
            }else if(MovimientoCursor.equalsIgnoreCase("e")){
                MoverCursor = false;
            }
        }while(MoverCursor);
    }
    static void DibujarMundo(){

    }
}
