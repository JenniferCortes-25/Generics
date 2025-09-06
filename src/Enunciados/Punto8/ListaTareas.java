package Enunciados.Punto8;

import java.util.*;

public class ListaTareas<T extends Comparable<T>> implements Iterable<T> {
    private ArrayList<T> tareas = new ArrayList<>();

    public void agregar(T tarea) {
        tareas.add(tarea);
    }

    // Iterador normal (0 → fin)
    @Override
    public Iterator<T> iterator() {
        return tareas.iterator();
    }

    // Iterador inverso (último → primero)
    public Iterator<T> iteradorInverso() {
        return new IteradorInverso();
    }

    // Clase interna del iterador inverso
    private class IteradorInverso implements Iterator<T> {
        private int indice = tareas.size() - 1;

        @Override
        public boolean hasNext() {
            return indice >= 0;
        }

        @Override
        public T next() {
            return tareas.get(indice--);
        }
    }

    // Obtener elementos entre min y max usando SOLO el iterador inverso
    public List<T> entre(T min, T max) {
        List<T> resultado = new ArrayList<>();
        Iterator<T> it = iteradorInverso();
        while (it.hasNext()) {
            T elem = it.next();
            if (elem.compareTo(min) >= 0 && elem.compareTo(max) <= 0) {
                resultado.add(elem);
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        ListaTareas<String> lista = new ListaTareas<>();
        lista.agregar("A");
        lista.agregar("B");
        lista.agregar("C");
        lista.agregar("D");

        System.out.println("Iterador normal:");
        for (String t : lista) {
            System.out.println(t);
        }

        System.out.println("Iterador inverso:");
        Iterator<String> itInv = lista.iteradorInverso();
        while (itInv.hasNext()) {
            System.out.println(itInv.next());
        }

        System.out.println("Entre B y D (usando inverso): " + lista.entre("B", "D"));
    }
}
