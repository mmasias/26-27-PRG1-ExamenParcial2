    import jva.util.Scanner;
    public class Examen {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] mosaicos = {" . ", "[#]", "~~~", "^Y^"};
        String[] materiales = {"suelo", "pared", "agua", "árbol"};
        String cursor = "<0>";

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        boolean estaJugardo = true;

       do { 
           mundo(mosaicos,filas, columnas);

           System.out.println("Material");
            int eleccionMateria=scanner.nextLine();

            limpiarPantalla();
            
       } while (!estaJugando);

    }



    static void mundo(String[] mosaicos, int fila, int columna) {
             for (int i = 0; i < filas; i++) {
            System.out.print(mosaicos[0]);
            for (int j = 1; i < columnas; i++) {
                System.out.print(mosaicos[0]);

            }

        }
    }

    
    static void movimiento(String cuersor) {

    }
    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}