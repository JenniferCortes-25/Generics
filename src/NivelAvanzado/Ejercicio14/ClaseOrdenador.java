package NivelAvanzado.Ejercicio14;

import java.util.Collections;
import java.util.List;

public class ClaseOrdenador <T extends Comparable<T>> {
    public void ordenar(List<T> lista) {
        Collections.sort(lista);
    }

    public static void main(String[] args) {
        ClaseOrdenador<String> ordStr = new ClaseOrdenador<>();
        List<String> nombres = List.of("Luis", "Ana", "Pedro", "Marta");

        // Como List.of devuelve inmutable, creamos una copia
        List<String> listaMutable = new java.util.ArrayList<>(nombres);

        ordStr.ordenar(listaMutable);
        System.out.println("Ordenados: " + listaMutable);
    }
}
