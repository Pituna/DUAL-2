package net.salesianos.matematico;

import net.salesianos.investigador.Investigador;
import net.salesianos.excepciones.MatrizInvalidaException;

public class Matematico extends Investigador {

    private int[][] resultadosActuales;

    public Matematico(String nombre, double sueldo) {
        super(nombre, "Matemático", sueldo);

        resultadosActuales = new int[][]{
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
    }

    // MULTIPLICAR MATRIZ
    public void trabajar(int numero) {

        for(int i=0; i<3; i++) {
            for(int j=0; j<3; j++) {
                resultadosActuales[i][j] *= numero;
            }
        }

        mostrarMatriz();
    }

    // SUMAR MATRICES
    public void trabajar(int[][] matriz) throws MatrizInvalidaException {

        if(matriz.length != 3 || matriz[0].length != 3) {
            throw new MatrizInvalidaException("La matriz debe ser 3x3");
        }

        for(int i=0; i<3; i++) {
            for(int j=0; j<3; j++) {
                resultadosActuales[i][j] += matriz[i][j];
            }
        }

        mostrarMatriz();
    }

    @Override
    public void trabajar() {
        System.out.println("El matemático está realizando cálculos.");
    }

    @Override
    public String estadoSueldo() {

        if(sueldo < 1800) {
            return "Solicitando aumento de sueldo.";
        }

        return "Sueldo correcto.";
    }

    public void mostrarMatriz() {

        System.out.println("Matriz actual:");

        for(int[] fila : resultadosActuales) {

            for(int valor : fila) {
                System.out.print(valor + " ");
            }

            System.out.println();
        }
    }
}