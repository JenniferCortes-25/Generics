package Enunciados.Punto9;

import java.util.*;

public class GestorPedidos {
    private LinkedList<Pedido> pedidos = new LinkedList<>();

    public void agregar(Pedido p) {
        pedidos.add(p);
    }

    // Orden alternativo: primero fecha ascendente, luego prioridad
    public void ordenarPorFechaYPrioridad() {
        pedidos.sort(Comparator.comparing(Pedido::getFecha).thenComparing(Pedido::getPrioridad));
    }

    public static void main(String[] args) {
        GestorPedidos gestor = new GestorPedidos();
        gestor.agregar(new Pedido("P1", 2, "2025-09-05"));
        gestor.agregar(new Pedido("P2", 1, "2025-09-01"));
        gestor.agregar(new Pedido("P3", 1, "2025-09-05"));

        System.out.println("Orden natural (prioridad):");
        gestor.pedidos.sort(null); // usa compareTo
        System.out.println(gestor.pedidos);

        System.out.println("Orden por fecha y prioridad:");
        gestor.ordenarPorFechaYPrioridad();
        System.out.println(gestor.pedidos);
    }
}
