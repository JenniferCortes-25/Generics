package Enunciados.Punto2;

import java.util.*;

public class DirectorioContactos {
    private LinkedList<Contacto> contactos = new LinkedList<>();

    public void agregar(Contacto c) {
        contactos.add(c);
    }

    // Buscar contactos cuyo email termina con dominio
    public List<Contacto> buscarPorDominio(String dominio) {
        List<Contacto> encontrados = new ArrayList<>();
        Iterator<Contacto> it = contactos.iterator();
        while (it.hasNext()) {
            Contacto c = it.next();
            if (c.getEmail().endsWith(dominio)) {
                encontrados.add(c);
            }
        }
        return encontrados;
    }

    // Ordenar por teléfono con Comparator
    public void ordenarPorTelefono() {
        contactos.sort(Comparator.comparing(Contacto::getTelefono));
    }

    public static void main(String[] args) {
        DirectorioContactos dir = new DirectorioContactos();
        dir.agregar(new Contacto("Ana", "5551", "ana@gmail.com"));
        dir.agregar(new Contacto("Luis", "5553", "luis@yahoo.com"));
        dir.agregar(new Contacto("Pedro", "5552", "pedro@gmail.com"));

        System.out.println("Contactos gmail: " + dir.buscarPorDominio("gmail.com"));
        dir.ordenarPorTelefono();
        System.out.println("Ordenados por teléfono: " + dir.contactos);
    }
}
