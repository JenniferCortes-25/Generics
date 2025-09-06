package NivelBasico.Ejercicio2;

public class MetodoMostrarElemento {
    public static <T> void mostrar(T elemento) {
        System.out.println("Elemento: " + elemento);
    }

    public static void main(String[] args) {
        MetodoMostrarElemento.mostrar("Texto");
        MetodoMostrarElemento.mostrar(42);
        MetodoMostrarElemento.mostrar(3.14);
    }
}
