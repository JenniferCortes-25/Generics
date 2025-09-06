package Enunciados.Punto4;

import java.util.*;
import java.util.function.Predicate;

public class HistorialMovimientos<T> {
    private ArrayDeque<T> movimientos = new ArrayDeque<>();
    private Predicate<T> filtro;

    public HistorialMovimientos(Predicate<T> filtro) {
        this.filtro = filtro;
    }

    public void agregar(T mov) {
        movimientos.add(mov);
    }

    // Itera con Iterator y devuelve primeros N que cumplen
    public List<T> primerosQueCumplen(int n) {
        List<T> resultado = new ArrayList<>();
        Iterator<T> it = movimientos.iterator();
        while (it.hasNext() && resultado.size() < n) {
            T elem = it.next();
            if (filtro.test(elem)) {
                resultado.add(elem);
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        HistorialMovimientos<Integer> hist = new HistorialMovimientos<>(x -> x > 10);
        hist.agregar(5);
        hist.agregar(15);
        hist.agregar(20);
        hist.agregar(8);

        System.out.println("Primeros 2 > 10: " + hist.primerosQueCumplen(2));
    }
}
