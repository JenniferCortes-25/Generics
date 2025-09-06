package NivelAvanzado.Ejercicio15;

public class ClaseCalculadoraAvanzada<T extends Number & Comparable<T>> {
    public double sumar(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }

    public double restar(T a, T b) {
        return a.doubleValue() - b.doubleValue();
    }

    public T maximo(T a, T b) {
        return (a.compareTo(b) >= 0) ? a : b;
    }

    public T minimo(T a, T b) {
        return (a.compareTo(b) <= 0) ? a : b;
    }

    public static void main(String[] args) {
        ClaseCalculadoraAvanzada<Integer> calcInt = new ClaseCalculadoraAvanzada<>();
        System.out.println("Suma: " + calcInt.sumar(5, 3));
        System.out.println("Resta: " + calcInt.restar(5, 3));
        System.out.println("Máximo: " + calcInt.maximo(5, 3));
        System.out.println("Mínimo: " + calcInt.minimo(5, 3));

        ClaseCalculadoraAvanzada<Double> calcDouble = new ClaseCalculadoraAvanzada<>();
        System.out.println("Suma: " + calcDouble.sumar(2.5, 4.5));
        System.out.println("Máximo: " + calcDouble.maximo(3.1, 3.7));
    }
}
