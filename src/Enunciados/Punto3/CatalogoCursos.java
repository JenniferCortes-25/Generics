package Enunciados.Punto3;

import java.util.*;

public class CatalogoCursos {
    private ArrayList<Curso> cursos = new ArrayList<>();

    public void agregar(Curso c) {
        cursos.add(c);
    }

    // Buscar cursos de un año usando SOLO Iterator
    public List<Curso> buscarPorAnio(int anio) {
        List<Curso> resultado = new ArrayList<>();
        Iterator<Curso> it = cursos.iterator();
        while (it.hasNext()) {
            Curso c = it.next();
            if (c.getAnio() == anio) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    // Ordenar por código con Comparator
    public void ordenarPorCodigo() {
        cursos.sort(Comparator.comparing(Curso::getCodigo));
    }

    public static void main(String[] args) {
        CatalogoCursos cat = new CatalogoCursos();
        cat.agregar(new Curso("CS101", "Programación", 2023));
        cat.agregar(new Curso("CS202", "Estructuras", 2024));
        cat.agregar(new Curso("CS102", "Bases de Datos", 2023));

        System.out.println("Cursos 2023: " + cat.buscarPorAnio(2023));
        cat.ordenarPorCodigo();
        System.out.println("Ordenados por código: " + cat.cursos);
    }
}
