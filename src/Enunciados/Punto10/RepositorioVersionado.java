package Enunciados.Punto10;

import java.util.*;

public class RepositorioVersionado<T> {
    private TreeMap<Integer, T> versiones = new TreeMap<>();

    public void agregar(int version, T objeto) {
        versiones.put(version, objeto);
    }

    // Buscar versión más cercana sin exceder el número dado
    public T obtenerCercana(int version) {
        Integer key = versiones.floorKey(version);
        return (key != null) ? versiones.get(key) : null;
    }

    public static void main(String[] args) {
        RepositorioVersionado<String> repo = new RepositorioVersionado<>();
        repo.agregar(1, "v1 inicial");
        repo.agregar(3, "v3 con cambios");
        repo.agregar(5, "v5 estable");

        System.out.println("Versión más cercana a 4: " + repo.obtenerCercana(4));
        System.out.println("Versión más cercana a 2: " + repo.obtenerCercana(2));
        System.out.println("Versión más cercana a 0: " + repo.obtenerCercana(0));
    }
}
