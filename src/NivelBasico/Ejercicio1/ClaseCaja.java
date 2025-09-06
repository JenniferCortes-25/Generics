package NivelBasico.Ejercicio1;

public class ClaseCaja<T> {
    private T contenido;

    public void guardar(T valor) {
        this.contenido = valor;
    }

    public T obtener() {
        return contenido;
    }

    public static void main(String[] args) {
        ClaseCaja<String> caja1 = new ClaseCaja<>();
        caja1.guardar("Hola Genéricos");
        System.out.println("Caja contiene: " + caja1.obtener());

        ClaseCaja<Integer> caja2 = new ClaseCaja<>();
        caja2.guardar(123);
        System.out.println("Caja contiene: " + caja2.obtener());
    }
}
