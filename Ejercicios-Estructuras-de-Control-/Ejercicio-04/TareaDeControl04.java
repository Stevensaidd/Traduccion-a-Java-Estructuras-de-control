/**
 * @author Steven Alexander Cabrera Guzman
 */
package tarea.de.control04;

import java.util.Scanner;

public class TareaDeControl04 {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nota: ");
        double nota = sc.nextDouble();

        if (nota >= 7) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }

        sc.close();
    }
}
