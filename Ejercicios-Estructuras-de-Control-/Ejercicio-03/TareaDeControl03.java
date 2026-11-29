/**
 * @author Steven Alexander Cabrera Guzman
 */
package tarea.de.control03;

import java.util.Scanner;

public class TareaDeControl03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Edad: ");
        int edad = sc.nextInt();

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        }

        sc.close();
    }
}
