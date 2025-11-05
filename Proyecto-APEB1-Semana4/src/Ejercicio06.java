import java.util.Scanner;
/**
 * Ejercicio06: Generar un solución que permita calcular y mostrar el pago mensual de un préstamo de 1 año de plazo.
 * Se debe ingresar el monto del préstamo y el interés mensual a cobrar.
 * @author José Maurad
 * @version 1.0
 */

public class Ejercicio06 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int monprestamo;
        double interesmen, pagomen;
        System.out.print("Deme el pago mensual: ");
        monprestamo = tcl.nextInt();
        interesmen = tcl.nextInt();
        pagomen = ((monprestamo * (interesmen/100)) + (monprestamo)) /12;
        System.out.println("Deme el pago mensual: " +pagomen);
    }
}

/**
 *run:
Deme el pago mensual: 2000 3
Deme el pago mensual: 171.66666666666666
BUILD SUCCESSFUL (total time: 5 seconds) 
 */
