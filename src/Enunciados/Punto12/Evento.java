package Enunciados.Punto12;

public class Evento implements Comparable<Evento> {
    private String titulo;
    private String fecha; // formato YYYY-MM-DD

    public Evento(String titulo, String fecha) {
        this.titulo = titulo;
        this.fecha = fecha;
    }

    public String getTitulo() { return titulo; }
    public String getFecha() { return fecha; }

    @Override
    public int compareTo(Evento otro) {
        return this.fecha.compareTo(otro.fecha);
    }

    @Override
    public String toString() {
        return titulo + " (" + fecha + ")";
    }
}
