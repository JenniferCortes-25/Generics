package Enunciados.Punto5;

import java.util.*;

public class RegistroAsistentes {
    private LinkedList<Asistente> asistentes = new LinkedList<>();

    public void agregar(Asistente a) {
        asistentes.add(a);
    }

    // Filtrar asistentes cuyo nombre comienza por una letra (Iterator)
    public List<Asistente> filtrarPorInicial(char letra) {
        List<Asistente> resultado = new ArrayList<>();
        Iterator<Asistente> it = asistentes.iterator();
        while (it.hasNext()) {
            Asistente a = it.next();
            if (a.getNombre().startsWith(String.valueOf(letra))) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    // Ordenar por nombre usando Comparator
    public void ordenarPorNombre() {
        asistentes.sort(Comparator.comparing(Asistente::getNombre));
    }

    public static void main(String[] args) {
        RegistroAsistentes reg = new RegistroAsistentes();
        reg.agregar(new Asistente("101", "Carlos"));
        reg.agregar(new Asistente("102", "Ana"));
        reg.agregar(new Asistente("103", "Beatriz"));

        System.out.println("Nombres que inician con A: " + reg.filtrarPorInicial('A'));
        reg.ordenarPorNombre();
        System.out.println("Ordenados por nombre: " + reg.asistentes);
    }
}
