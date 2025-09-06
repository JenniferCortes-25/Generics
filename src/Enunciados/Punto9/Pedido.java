package Enunciados.Punto9;

public class Pedido implements Comparable<Pedido> {
    private String id;
    private int prioridad;   // menor número = más prioritario
    private String fecha;    // formato "YYYY-MM-DD"

    public Pedido(String id, int prioridad, String fecha) {
        this.id = id;
        this.prioridad = prioridad;
        this.fecha = fecha;
    }

    public int getPrioridad() { return prioridad; }
    public String getFecha() { return fecha; }
    public String getId() { return id; }

    // Orden natural: por prioridad
    @Override
    public int compareTo(Pedido otro) {
        return Integer.compare(this.prioridad, otro.prioridad);
    }

    @Override
    public String toString() {
        return "Pedido{" + id + ", prioridad=" + prioridad + ", fecha=" + fecha + "}";
    }
}
