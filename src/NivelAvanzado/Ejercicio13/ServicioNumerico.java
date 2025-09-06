package NivelAvanzado.Ejercicio13;

import java.util.List;

public class ServicioNumerico<T extends Number & Comparable<T>> implements InterfaceServicio<T> {
    @Override
    public T minimo(List<T> lista) {
        if (lista == null || lista.isEmpty()) return null;
        T min = lista.get(0);
        for (T elem : lista) {
            if (elem.compareTo(min) < 0) min = elem;
        }
        return min;
    }

    @Override
    public T maximo(List<T> lista) {
        if (lista == null || lista.isEmpty()) return null;
        T max = lista.get(0);
        for (T elem : lista) {
            if (elem.compareTo(max) > 0) max = elem;
        }
        return max;
    }

    public static void main(String[] args) {
        ServicioNumerico<Integer> servicio = new ServicioNumerico<>();
        List<Integer> numeros = List.of(10, 3, 7, 25, 1);

        System.out.println("Mínimo: " + servicio.minimo(numeros));
        System.out.println("Máximo: " + servicio.maximo(numeros));
    }
}
