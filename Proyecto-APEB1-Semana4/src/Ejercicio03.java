import java.util.Scanner;
/**
 * Ejercicio03: Se desea desarrollar un algoritmo que permita mostrar la tabla de
 * multiplicar de un número ingresado por el usuario; solo en el caso que el valor
 * del número esté entre 2 y 6. No use aún, ciclos repetitivos.
 * @author José Maurad
 * @version 1.0
 */

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tabla;
        System.out.print("Que tabla deseas? (2-6): ");
        tabla = tcl.nextInt();
        if ( ( tabla >= 2) && (tabla <=6) ){ //Inicio del si
            System.out.println(tabla + "*" + 1 +"=" + (tabla*1));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*2));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*3));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*4));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*5));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*6));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*7));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*8));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*9));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*10));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*11));
            System.out.println(tabla + "*" + 1 +"=" + (tabla*12));} 
        //Fin del si por si
        else
        { //Inicio del NO
            System.out.println("ERR000000000R !!!!!!!");
            System.out.println("NO TE PUEDO PRESENTAR ESA TABLA");
        } //Fin del NO
    }//FIN DEL MAIN
}//FIN DE LA CLASE

/**
 * run:
Que tabla deseas? (2-6): 3
3*1=3
3*1=6
3*1=9
3*1=12
3*1=15
3*1=18
3*1=21
3*1=24
3*1=27
3*1=30
3*1=33
3*1=36
BUILD SUCCESSFUL (total time: 2 seconds)
 */
