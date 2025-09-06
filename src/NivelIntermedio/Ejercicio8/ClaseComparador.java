package NivelIntermedio.Ejercicio8;

public class ClaseComparador <T extends Comparable<T>> {
    public T mayor(T a, T b) {
        return (a.compareTo(b) >= 0) ? a : b;
    }

    public static void main(String[] args) {
        ClaseComparador<Integer> compInt = new ClaseComparador<>();
        System.out.println("Mayor entre 5 y 9: " + compInt.mayor(5, 9));

        ClaseComparador<String> compStr = new ClaseComparador<>();
        System.out.println("Mayor entre 'Hola' y 'Adiós': " + compStr.mayor("Hola", "Adiós"));
    }
}
