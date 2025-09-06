package NivelAvanzado.Ejercicio12;

public class MetodoProcesar {
    public static <T extends Runnable & Comparable<T>> int procesar(T obj1, T obj2) {
        obj1.run();
        obj2.run();
        return obj1.compareTo(obj2);
    }

    // Clase ejemplo que es Runnable y Comparable
    static class Tarea implements Runnable, Comparable<Tarea> {
        private String nombre;
        private int prioridad;

        public Tarea(String nombre, int prioridad) {
            this.nombre = nombre;
            this.prioridad = prioridad;
        }

        @Override
        public void run() {
            System.out.println("Ejecutando tarea: " + nombre);
        }

        @Override
        public int compareTo(Tarea otra) {
            return Integer.compare(this.prioridad, otra.prioridad);
        }
    }

    public static void main(String[] args) {
        Tarea t1 = new Tarea("Enviar correo", 1);
        Tarea t2 = new Tarea("Generar reporte", 2);

        int resultado = procesar(t1, t2);
        System.out.println("Comparación de tareas: " + resultado);
    }
}
