package Enunciados.Punto7;

public class Revista implements Comparable<Revista>{
    private String titulo;
    private int mes;
    private int anio;

    public Revista(String titulo, int mes, int anio) {
        this.titulo = titulo;
        this.mes = mes;
        this.anio = anio;
    }

    public int getMes() { return mes; }
    public int getAnio() { return anio; }
    public String getTitulo() { return titulo; }

    @Override
    public int compareTo(Revista otra) {
        return this.titulo.compareTo(otra.titulo);
    }

    @Override
    public String toString() {
        return titulo + " (" + mes + "/" + anio + ")";
    }
}
