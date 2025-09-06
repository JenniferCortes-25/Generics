package Enunciados.Punto11;

import java.util.*;

public class ColaAtencionPacientes {
    private PriorityQueue<Paciente> cola = new PriorityQueue<>();
    private int contadorLlegada = 0;

    public void ingresar(String nombre, int prioridad) {
        cola.add(new Paciente(nombre, prioridad, contadorLlegada++));
    }

    public Paciente atender() {
        return cola.poll();
    }

    public static void main(String[] args) {
        ColaAtencionPacientes cola = new ColaAtencionPacientes();
        cola.ingresar("Ana", 2);
        cola.ingresar("Luis", 1);
        cola.ingresar("Marta", 1);
        cola.ingresar("Pedro", 3);

        System.out.println("Atendiendo pacientes en orden:");
        while (true) {
            Paciente p = cola.atender();
            if (p == null) break;
            System.out.println(p);
        }
    }
}
