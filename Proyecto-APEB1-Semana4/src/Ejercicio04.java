import java.util.Scanner;
/**
 * Ejercicio04: Generar un algoritmo que permita calcular y mostrar el 
 * valor de la planilla de teléfono de un casa. Se debe ingresar el 
 * costo por minutos, el número de minutos consumidos en el mes.
 * @author José Maurad
 * @version 1.0
 */

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double costominutos, minutostotales, total;
        System.out.print("Deme el costo por minutos, minutos consumidos: ");
        costominutos = tcl.nextDouble();
        minutostotales = tcl.nextDouble();
        total = costominutos * minutostotales;
        System.out.println("El total a pagar es: " +total);
    }
}

/**
 *run:
Deme el costo por minutos, minutos consumidos: 5 7
El total a pagar es: 35.0
BUILD SUCCESSFUL (total time: 2 seconds)
 */
