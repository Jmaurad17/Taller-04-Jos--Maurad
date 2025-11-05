import java.util.Scanner;
/**
 * Ejercicio09 : Desarrolle una solución que determine el estado académico de una 
 * persona estudiante en una asignatura universitaria a partir de una calificación 
 * de evaluación continua, una calificación de examen final y un porcentaje de 
 * asistencia. La regla institucional establece que:
 * La asistencia mínima debe alcanzarse para ser evaluado
 * Existe una nota mínima en el examen final, y
 * La nota final se calcula combinando evaluación continua y examen final.
 * La salida debe indicar “Aprobado”, “Supletorio” o “Reprobado”), y mostrar la nota final redondeada a un decimal.
 * @author José Maurad
 * @version 1.0
 */

public class Ejercicio09 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double asisminima, notaminexamen,fineva,notafin;
        System.out.print("Ingrese la asitencia: ");
        asisminima = tcl.nextDouble();
        if (asisminima > 6){
            System.out.print("Ingrese la nota minima del examen: ");
            notaminexamen = tcl.nextDouble();
            System.out.print("Ingrese la nota final del estudiante en la asignatura: ");
            fineva= tcl.nextDouble();
            if (fineva >= 5 ){
                notafin = (notaminexamen + fineva / 2);
                notafin = Math.round(notafin * 10.0)/10.0;
                if (notafin >= 7)
                    System.out.print("El estudiante esta aprobado ");
                else if (notafin > 4)
                    System.out.print("El estudiante esta en supletorios ");
                else
                    System.out.print("El estudiante esta reprobado ");                   
                }
            else
                System.out.print("El estudiante no alcanzo el minimo de calificion de evaluacion continua ");
        }
        else 
            System.out.print("Si el estudiante no cumple la asistencia minima ");
    }
}

/**
 *run:
Ingrese la asitencia: 8
Ingrese la nota minima del examen: 2
Ingrese la nota final del estudiante en la asignatura: 6
El estudiante esta en supletorios BUILD SUCCESSFUL (total time: 10 seconds)
 */