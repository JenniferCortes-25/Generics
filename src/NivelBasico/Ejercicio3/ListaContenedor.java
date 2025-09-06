package NivelBasico.Ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class ListaContenedor<T> implements InterfaceContenedor<T> {
    private List<T> lista = new ArrayList<>();

    @Override
    public void agregar(T item) {
        lista.add(item);
    }

    @Override
    public T obtener(int indice) {
        return lista.get(indice);
    }

    public static void main(String[] args) {
        ListaContenedor<String> contenedor = new ListaContenedor<>();
        contenedor.agregar("Uno");
        contenedor.agregar("Dos");

        System.out.println("Elemento 0: " + contenedor.obtener(0));
        System.out.println("Elemento 1: " + contenedor.obtener(1));
    }
}
