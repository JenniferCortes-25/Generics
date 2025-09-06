package NivelIntermedio.Ejercicio10;

public class MetodoImprimirMayor {
    public static <T extends Number & Comparable<T>> T imprimirMayor(T a, T b) {
        T mayor = (a.compareTo(b) >= 0) ? a : b;
        System.out.println("Mayor es: " + mayor);
        return mayor;
    }

    public static void main(String[] args) {
        imprimirMayor(10, 20);         // Integer
        imprimirMayor(3.5, 2.8);       // Double
        imprimirMayor(100L, 50L);      // Long
    }
}
