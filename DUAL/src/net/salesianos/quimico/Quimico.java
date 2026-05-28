package net.salesianos.quimico;
import net.salesianos.investigador.Investigador;
import net.salesianos.trabajoDual.TrabajoDual;
import java.util.ArrayList;
import java.util.Collections;

public class Quimico extends Investigador implements TrabajoDual {

    private ArrayList<String> elementos;

    public Quimico(String nombre, double sueldo) {
        super(nombre, "Químico", sueldo);

        elementos = new ArrayList<>();
    }

    public void añadirElemento(String elemento) {
        elementos.add(elemento);
    }

    @Override
    public String estadoSueldo() {

        if(sueldo < 1200) {
            return "Solicitando aumento de sueldo.";
        }

        return "Sueldo correcto.";
    }

    @Override
    public void trabajar() {

        Collections.reverse(elementos);

        System.out.println("Elementos mezclados:");
        System.out.println(elementos);
    }

    @Override
    public void trabajoDual() {

        elementos.sort((a,b) -> a.length() - b.length());

        elementos.remove(elementos.size()-1);

        System.out.println("Trabajo dual realizado:");
        System.out.println(elementos);
    }
}