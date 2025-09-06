package NivelBasico.Ejercicio4;

import java.util.Arrays;

public class MetodoIntercambiar {
    public static <T> void intercambiar(T[] arreglo, int i, int j) {
        T temp = arreglo[i];
        arreglo[i] = arreglo[j];
        arreglo[j] = temp;
    }

    public static void main(String[] args) {
        String[] nombres = {"Ana", "Luis", "Pedro"};
        System.out.println("Antes: " + Arrays.toString(nombres));
        intercambiar(nombres, 0, 2);
        System.out.println("Después: " + Arrays.toString(nombres));

        Integer[] numeros = {1, 2, 3, 4};
        System.out.println("Antes: " + Arrays.toString(numeros));
        intercambiar(numeros, 1, 3);
        System.out.println("Después: " + Arrays.toString(numeros));
    }
}
