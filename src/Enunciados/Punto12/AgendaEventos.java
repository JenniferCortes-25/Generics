package Enunciados.Punto12;

import java.util.*;

public class AgendaEventos implements Iterable<Evento> {
    private TreeSet<Evento> eventos = new TreeSet<>();

    public void agregar(Evento e) {
        eventos.add(e);
    }

    // Iterador que devuelve solo los eventos dentro del rango
    public Iterator<Evento> iteradorRango(String inicio, String fin) {
        Evento eInicio = new Evento("", inicio);
        Evento eFin = new Evento("", fin);
        return eventos.subSet(eInicio, true, eFin, true).iterator();
    }

    @Override
    public Iterator<Evento> iterator() {
        return eventos.iterator();
    }

    public static void main(String[] args) {
        AgendaEventos agenda = new AgendaEventos();
        agenda.agregar(new Evento("Reunión", "2025-09-01"));
        agenda.agregar(new Evento("Examen", "2025-09-10"));
        agenda.agregar(new Evento("Fiesta", "2025-09-20"));

        System.out.println("Todos los eventos:");
        for (Evento e : agenda) {
            System.out.println(e);
        }

        System.out.println("Eventos entre 2025-09-05 y 2025-09-15:");
        Iterator<Evento> it = agenda.iteradorRango("2025-09-05", "2025-09-15");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
