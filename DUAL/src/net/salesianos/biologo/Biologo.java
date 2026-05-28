package net.salesianos.biologo;
import net.salesianos.investigador.Investigador;
import net.salesianos.trabajoDual.TrabajoDual;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Biologo extends Investigador implements TrabajoDual {

    private ArrayList<String> especimenes;

    public Biologo(String nombre, double sueldo) {
        super(nombre, "Biólogo", sueldo);

        especimenes = new ArrayList<>();
    }

    public void añadirEspecimen(String especimen) {
        especimenes.add(especimen);
    }

    @Override
    public String estadoSueldo() {

        if(sueldo < 1500) {
            return "Solicitando aumento de sueldo.";
        }

        return "Sueldo correcto.";
    }

    @Override
    public void trabajar() {

        if(especimenes.isEmpty()) {
            System.out.println("No hay especímenes.");
            return;
        }

        Collections.sort(especimenes,
                Comparator.comparingInt(String::length));

        especimenes.remove(especimenes.size()-1);

        System.out.println("Lista ordenada:");
        System.out.println(especimenes);
    }

    @Override
    public void trabajoDual() {

        Collections.reverse(especimenes);

        System.out.println("Lista invertida:");
        System.out.println(especimenes);
    }
}