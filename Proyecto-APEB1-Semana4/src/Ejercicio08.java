import java.util.Scanner;
/**
 * Ejercicio08 :Se debe generar una solución que permita calcular y mostrar el valor total
 * a pagar mensual de servicios digitales de una persona. Los servicios digitales son: netflix,
 * youtube premium, dropbox, spotify. Si la persona es menor a 30 años se descuenta el 20% del total mensual.
 * @author José Maurad
 * @version 1.0
 */

public class Ejercicio08 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int edad;
        double costonetflix, costoyoutubepremium, costodropbox, costospotify,total,descuento;
        System.out.print("Deme la edad de la persona: ");
        edad = tcl.nextInt();
        System.out.print("Deme el valor a pagar de netflix: ");
        costonetflix= tcl.nextDouble();
        System.out.print("Deme el valor a pagar de youtube premium: ");
        costoyoutubepremium = tcl.nextDouble();
        System.out.print("Deme el valor a pagar de dropbox: ");
        costodropbox = tcl.nextDouble();
        System.out.print("Deme el valor a pagar de spotify: ");
        costospotify = tcl.nextDouble();
        total = (costonetflix + costoyoutubepremium + costodropbox + costospotify );
        descuento = (total * 0.20);
        descuento = total - descuento;
        if (edad < 30){
            System.out.print("Si la persona es menor a 30 años se aplica el descuento: " +descuento);
        }
        else
            System.out.print("El total a pagar es: " +total);
    }
}

/**
*run:
Deme la edad de la persona: 28
Deme el valor a pagar de netflix: 7
Deme el valor a pagar de youtube premium: 9
Deme el valor a pagar de dropbox: 10
Deme el valor a pagar de spotify: 4
Si la persona es menor a 30 a�os se aplica el descuento: 24.0BUILD SUCCESSFUL (total time: 21 seconds)
 */
