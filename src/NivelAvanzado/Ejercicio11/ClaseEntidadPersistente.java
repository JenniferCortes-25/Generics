package NivelAvanzado.Ejercicio11;

public class ClaseEntidadPersistente <T extends Number & Comparable<T>>
        implements Comparable<ClaseEntidadPersistente<T>> {
    private T valor;

    public ClaseEntidadPersistente(T valor) {
        this.valor = valor;
    }

    public T getValor() {
        return valor;
    }

    @Override
    public int compareTo(ClaseEntidadPersistente<T> otra) {
        return this.valor.compareTo(otra.valor);
    }

    @Override
    public String toString() {
        return "EntidadPersistente(" + valor + ")";
    }

    public static void main(String[] args) {
        ClaseEntidadPersistente<Integer> e1 = new ClaseEntidadPersistente<>(10);
        ClaseEntidadPersistente<Integer> e2 = new ClaseEntidadPersistente<>(20);

        System.out.println(e1 + " vs " + e2 + " => " + e1.compareTo(e2));
    }

}
