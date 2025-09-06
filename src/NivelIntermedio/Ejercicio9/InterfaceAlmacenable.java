package NivelIntermedio.Ejercicio9;

public interface InterfaceAlmacenable <T extends Comparable<T>> {
    void guardar(T item);
    T maximo();
}
