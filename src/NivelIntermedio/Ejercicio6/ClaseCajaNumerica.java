package NivelIntermedio.Ejercicio6;

public class ClaseCajaNumerica <T extends Number> {
    private T numero;

    public ClaseCajaNumerica(T numero) {
        this.numero = numero;
    }

    public double doble() {
        return numero.doubleValue() * 2;
    }

    public T getNumero() {
        return numero;
    }

    public static void main(String[] args) {
        ClaseCajaNumerica<Integer> cajaInt = new ClaseCajaNumerica<>(10);
        System.out.println("Doble de " + cajaInt.getNumero() + " = " + cajaInt.doble());

        ClaseCajaNumerica<Double> cajaDouble = new ClaseCajaNumerica<>(5.5);
        System.out.println("Doble de " + cajaDouble.getNumero() + " = " + cajaDouble.doble());
    }
}
