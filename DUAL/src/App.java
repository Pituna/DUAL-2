import 
net.salesianos.excepciones.MatrizInvalidaException;
import net.salesianos.matematico.Matematico;
import net.salesianos.biologo.Biologo;
import net.salesianos.quimico.Quimico;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Matematico matematico =
                new Matematico("Alan", 1700);

        Biologo biologo =
                new Biologo("Darwin", 1600);

        Quimico quimico =
                new Quimico("Marie", 1100);

        biologo.añadirEspecimen("Lobo");
        biologo.añadirEspecimen("Elefante");
        biologo.añadirEspecimen("Hormiga");

        quimico.añadirElemento("H");
        quimico.añadirElemento("O");
        quimico.añadirElemento("Na");

        int opcion;

        do {

            System.out.println("\n=== SEDE DE INVESTIGADORES ===");
            System.out.println("1. Matemático");
            System.out.println("2. Biólogo");
            System.out.println("3. Químico");
            System.out.println("0. Salir");

            opcion = sc.nextInt();

            switch(opcion) {

                case 1:

                    matematico.identificacion();

                    System.out.println(matematico.estadoSueldo());

                    matematico.trabajar(2);

                    try {

                        int[][] matriz = {
                                {1,1,1},
                                {1,1,1},
                                {1,1,1}
                        };

                        matematico.trabajar(matriz);

                    } catch (MatrizInvalidaException e) {

                        System.out.println("ERROR: " + e.getMessage());

                    } finally {

                        System.out.println("Operación matemática finalizada.");
                    }

                    break;

                case 2:

                    biologo.identificacion();

                    System.out.println(biologo.estadoSueldo());

                    biologo.trabajar();

                    biologo.trabajoDual();

                    break;

                case 3:

                    quimico.identificacion();

                    System.out.println(quimico.estadoSueldo());

                    quimico.trabajar();

                    quimico.trabajoDual();

                    break;

                case 0:

                    System.out.println("Saliendo...");

                    break;

                default:

                    System.out.println("Opción inválida.");
            }

        } while(opcion != 0);

        sc.close();
    }
}