package NivelBasico.Ejercicio5;

public class ClasePar<T> {
    private T primero;
    private T segundo;

    public ClasePar(T primero, T segundo) {
        this.primero = primero;
        this.segundo = segundo;
    }

    public boolean sonIguales() {
        return primero.equals(segundo);
    }

    @Override
    public String toString() {
        return "(" + primero + ", " + segundo + ")";
    }

    public static void main(String[] args) {
        ClasePar<String> par1 = new ClasePar<>("Hola", "Hola");
        System.out.println(par1 + " ¿Son iguales? " + par1.sonIguales());

        ClasePar<Integer> par2 = new ClasePar<>(5, 10);
        System.out.println(par2 + " ¿Son iguales? " + par2.sonIguales());
    }
}
