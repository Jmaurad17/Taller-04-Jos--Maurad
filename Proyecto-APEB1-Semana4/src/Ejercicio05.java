import java.util.Scanner;
/**
 * Ejercicio05: Generar un algoritmo que permita calcular y mostrar el costos de una computadora
 * de escritorio. La misma es comprada por partes; CPU, teclado, pantalla, ratón.
 * @author José Maurad
 * @version 1.0
 */

public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double cpu, teclado, pantalla, raton, total;
        System.out.print("Ingrese el precio del cpu, teclado, pantalla, raton: ");
        cpu = tcl.nextInt();
        teclado = tcl.nextInt();
        pantalla = tcl.nextInt();
        raton = tcl.nextInt();
        total = cpu + teclado + pantalla + raton;
        System.out.println("Dame el valor total de la computadora:" +total); 
    }
}

/**
 *run:
Ingrese el precio del cpu, teclado, pantalla, raton: 20 30 40 50
Dame el valor total de la computadora:140.0
BUILD SUCCESSFUL (total time: 18 seconds) 
 */