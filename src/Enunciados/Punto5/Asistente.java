package Enunciados.Punto5;

public class Asistente implements Comparable<Asistente>{
    private String documento;
    private String nombre;

    public Asistente(String documento, String nombre) {
        this.documento = documento;
        this.nombre = nombre;
    }

    public String getDocumento() { return documento; }
    public String getNombre() { return nombre; }

    @Override
    public int compareTo(Asistente otro) {
        return this.documento.compareTo(otro.documento);
    }

    @Override
    public String toString() {
        return documento + " - " + nombre;
    }
}
