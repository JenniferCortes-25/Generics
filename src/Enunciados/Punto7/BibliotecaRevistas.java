package Enunciados.Punto7;

import java.util.*;

public class BibliotecaRevistas {
    private LinkedList<Revista> revistas = new LinkedList<>();

    public void agregar(Revista r) {
        revistas.add(r);
    }

    // Devuelve revistas en un rango de años usando SOLO Iterator
    public List<Revista> buscarEnRango(int anioInicio, int anioFin) {
        List<Revista> resultado = new ArrayList<>();
        Iterator<Revista> it = revistas.iterator();
        while (it.hasNext()) {
            Revista r = it.next();
            if (r.getAnio() >= anioInicio && r.getAnio() <= anioFin) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    // Comparator alternativo: año asc, mes asc, título
    public void ordenarPorFecha() {
        revistas.sort(Comparator
                .comparing(Revista::getAnio)
                .thenComparing(Revista::getMes)
                .thenComparing(Revista::getTitulo));
    }

    public static void main(String[] args) {
        BibliotecaRevistas bib = new BibliotecaRevistas();
        bib.agregar(new Revista("Ciencia", 5, 2020));
        bib.agregar(new Revista("Historia", 3, 2019));
        bib.agregar(new Revista("Arte", 7, 2021));

        System.out.println("Revistas entre 2019 y 2020: " + bib.buscarEnRango(2019, 2020));
        bib.ordenarPorFecha();
        System.out.println("Ordenadas por fecha: " + bib.revistas);
    }
}
