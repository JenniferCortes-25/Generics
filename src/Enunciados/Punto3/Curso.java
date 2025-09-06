package Enunciados.Punto3;

public class Curso {
    private String codigo;
    private String nombre;
    private int anio;

    public Curso(String codigo, String nombre, int anio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.anio = anio;
    }

    public int getAnio() { return anio; }
    public String getCodigo() { return codigo; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + anio + ")";
    }
}
