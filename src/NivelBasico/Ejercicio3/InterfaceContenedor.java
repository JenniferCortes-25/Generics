package NivelBasico.Ejercicio3;

public interface InterfaceContenedor<T> {
    void agregar(T item);
    T obtener(int indice);
}
