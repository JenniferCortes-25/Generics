package Enunciados.Punto11;

public class Paciente implements Comparable<Paciente> {
    private String nombre;
    private int prioridad; // 1 = más urgente
    private int ordenLlegada;

    public Paciente(String nombre, int prioridad, int ordenLlegada) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.ordenLlegada = ordenLlegada;
    }

    public String getNombre() { return nombre; }

    // Orden: prioridad, luego ordenLlegada
    @Override
    public int compareTo(Paciente otro) {
        int cmp = Integer.compare(this.prioridad, otro.prioridad);
        if (cmp == 0) {
            return Integer.compare(this.ordenLlegada, otro.ordenLlegada);
        }
        return cmp;
    }

    @Override
    public String toString() {
        return nombre + " (prioridad " + prioridad + ", llegada " + ordenLlegada + ")";
    }
}
