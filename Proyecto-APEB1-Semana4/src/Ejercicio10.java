import java.util.Scanner;
/**
 * Ejercicio10 :El programa debe calcular el área del polígono. La figura se compone de un cuadrado perfecto (A),
 * tres triángulos rectángulos iguales (B, C, E), cuya base mide lo mismo que uno de los lados del cuadrado, y un
 * rectángulo (D) cuyo ancho mide lo mismo que uno de los lados del cuadrado, mientras que la altura mide lo mismo
 * que la altura de los triángulos. Se pide que haga un programa que calcule el área total.Por cultura general, sabemos
 * que el área de un rectángulo se calcula multiplicando su base por su altura; el área de un triángulo rectángulo 
 * se calcula multiplicando su base por su altura, y luego dividiendo el resultado entre dos; finalmente, el área de
 * un cuadrado se calcula elevando al cuadrado la medida de uno de sus lados.
 * @author José Maurad
 * @version 1.0
 */

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double var1 = 2, var2 = 3, basetriangulo, alttriangulo,triangulo,cuadrado,
                Totalladoscuadrado,rectangulo, areatot;
        System.out.print("Deme la base de triangulo: ");
        basetriangulo = tcl.nextDouble();
        System.out.print("Deme la altura del triangulo: ");
        alttriangulo = tcl.nextDouble();
        triangulo = (basetriangulo * alttriangulo)/var1;
        triangulo = triangulo * var2;
        rectangulo = basetriangulo * alttriangulo;
        Totalladoscuadrado = Math.pow(alttriangulo, var1);
        System.out.print("El area de los tres triangulos es: "+triangulo+ ", El area del rectangulo es: " +rectangulo+
                ", El area del cuadrado: " +Totalladoscuadrado);
        areatot = triangulo + rectangulo + Totalladoscuadrado;
        System.out.print("El area total del poligono es:" +areatot);
    }
}

/**
 * 
 */
