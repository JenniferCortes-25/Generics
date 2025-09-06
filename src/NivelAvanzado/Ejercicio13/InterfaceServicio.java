package NivelAvanzado.Ejercicio13;

import java.util.List;

public interface InterfaceServicio <T extends Number & Comparable<T>> {
    T minimo(List<T> lista);
    T maximo(List<T> lista);
}
