package NivelIntermedio.Ejercicio7;

public class MetodoSumar {
    public static <T extends Number> double sumar(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static void main(String[] args) {
        System.out.println("Suma enteros: " + sumar(5, 10));
        System.out.println("Suma decimales: " + sumar(3.2, 4.8));
        System.out.println("Suma mixta: " + sumar(7, 2.5));
    }
}
