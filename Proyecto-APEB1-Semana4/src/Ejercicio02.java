import java.util.Scanner;
/**
 * Ejercicio02: Generar un algoritmo que permite ingresar los gastos de tres hijos de un padre de familia; 
 * calcular y mostrar el total de gastos de los hijos del padre de familia.
 * @author José Maurad
 * @version 1.0
 */

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int gasto1, gasto2, gasto3;
        double respuesta;
        System.out.print("Deme el gasto 1, gasto 2, gasto 3: ");
        gasto1 = tcl.nextInt();
        gasto2 = tcl.nextInt();
        gasto3 = tcl.nextInt();
        respuesta = gasto1 + gasto2 + gasto3;
        System.out.print("Dame el gasto de los hijos:" +respuesta);
    }
}

/**
*run:
Deme el gasto 1, gasto 2, gasto 3: 300 500 600
Dame el gasto de los hijos:1400.0BUILD SUCCESSFUL (total time: 8 seconds)
 */
