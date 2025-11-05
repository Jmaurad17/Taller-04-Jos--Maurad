import java.util.Scanner;
/**
 * Ejercicio07: Generar un algoritmo que permita calcular y mostrar el valor a cancelar
 * de una planilla de luz. Se debe ingresar el valor de costo por kilovatio/hora y el 
 * número de kilovatios consumidos en el mes. Si el usuario tiene edad mayor a 65 años, se debe descontar el 10%.
 * @author José Maurad
 * @version 1.0
 */

public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int edad;
        double costo, numkcm, valorluz,descuento;
        System.out.print("Deme la edad de la persona: ");
        edad = tcl.nextInt();
        System.out.print("Deme el costo por kilovatio/hora: ");
        costo = tcl.nextDouble();
        System.out.print("Deme el número de kilovatios en el mes: ");
        numkcm = tcl.nextDouble();
        System.out.print("Deme el valor de la planulla de luz: ");
        valorluz = (costo * numkcm);
        descuento = (valorluz * 0.10);
        descuento = valorluz - descuento;
        if (edad > 65){
            System.out.print("Si el cliente es mayor de 65 años aplica el descuento:" +descuento);
        }
        else 
            System.out.print(" EL valor de la planilla de consumo es: " + valorluz);
    }
}

/**
 * run:
Deme la edad de la persona: 64
Deme el costo por kilovatio/hora: 5
Deme el n�mero de kilovatios en el mes: 300
Deme el valor de la planulla de luz:  EL valor de la planilla de consumo es: 1500.0BUILD SUCCESSFUL (total time: 47 seconds)
 */