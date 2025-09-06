package Enunciados.Punto1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class InventarioCaja<T extends Comparable<T>> {
    private List<T> elementos = new ArrayList<>();

    public void agregar(T item) {
        elementos.add(item);
    }

    // Retorna los elementos mayores que el umbral, usando SOLO Iterator
    public List<T> mayoresQue(T umbral) {
        List<T> resultado = new ArrayList<>();
        Iterator<T> it = elementos.iterator();
        while (it.hasNext()) {
            T elem = it.next();
            if (elem.compareTo(umbral) > 0) {
                resultado.add(elem);
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        InventarioCaja<Integer> inv = new InventarioCaja<>();
        inv.agregar(5);
        inv.agregar(15);
        inv.agregar(8);

        System.out.println("Mayores que 7: " + inv.mayoresQue(7));
    }
}
