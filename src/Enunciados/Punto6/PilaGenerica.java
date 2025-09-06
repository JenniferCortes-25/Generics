package Enunciados.Punto6;

import java.util.*;
import java.util.function.Predicate;

public class PilaGenerica<T> {
    private LinkedList<T> pila = new LinkedList<>();

    public void apilar(T item) {
        pila.push(item);
    }

    public T desapilar() {
        return pila.pop();
    }

    // Extraer hasta "max" elementos que cumplan el predicado (Iterator)
    public List<T> extraerSi(Predicate<T> p, int max) {
        List<T> resultado = new ArrayList<>();
        Iterator<T> it = pila.iterator();
        while (it.hasNext() && resultado.size() < max) {
            T elem = it.next();
            if (p.test(elem)) {
                resultado.add(elem);
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        PilaGenerica<Integer> pila = new PilaGenerica<>();
        pila.apilar(5);
        pila.apilar(12);
        pila.apilar(20);
        pila.apilar(7);

        System.out.println("Extraídos <=10: " + pila.extraerSi(x -> x <= 10, 2));
        System.out.println("La pila original sigue intacta.");
    }
}
