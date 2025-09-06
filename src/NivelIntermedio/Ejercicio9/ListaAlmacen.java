package NivelIntermedio.Ejercicio9;

import java.util.ArrayList;
import java.util.List;

public class ListaAlmacen <T extends Comparable<T>> implements InterfaceAlmacenable<T> {
    private List<T> elementos = new ArrayList<>();

    @Override
    public void guardar(T item) {
        elementos.add(item);
    }

    @Override
    public T maximo() {
        if (elementos.isEmpty()) return null;
        T max = elementos.get(0);
        for (T elem : elementos) {
            if (elem.compareTo(max) > 0) {
                max = elem;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        ListaAlmacen<Integer> numeros = new ListaAlmacen<>();
        numeros.guardar(5);
        numeros.guardar(12);
        numeros.guardar(8);
        System.out.println("Máximo en lista: " + numeros.maximo());

        ListaAlmacen<String> palabras = new ListaAlmacen<>();
        palabras.guardar("Hola");
        palabras.guardar("Zorro");
        palabras.guardar("Adiós");
        System.out.println("Máximo en lista: " + palabras.maximo());
    }
}
