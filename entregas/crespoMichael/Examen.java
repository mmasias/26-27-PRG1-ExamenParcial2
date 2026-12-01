
public class Examen {
    public static void main(String[] args) {
        
        
        final string[] PREDETERMINADO = { " . "};
        final String[] MOSAICOS = { " . ", "[#]", "~~~", "^Y^" };
        final String[] MATERIALES = { "suelo", "pared", "agua", "árbol" };
        final String PERSONAJE = "<0>"; 

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

    }


    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
