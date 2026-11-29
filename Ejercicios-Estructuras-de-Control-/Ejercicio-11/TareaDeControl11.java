/**
 * @author Steven Alexander Cabrera Guzman
 */
package tarea.de.control11;

import java.util.Scanner;

public class TareaDeControl11 {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Numero 1: ");
        double mayor = sc.nextDouble();
        double menor = mayor;

        for (int i = 2; i <= 10; i++) {
            System.out.print("Numero " + i + ": ");
            double numero = sc.nextDouble();

            if (numero > mayor) {
                mayor = numero;
            }

            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("Numero mayor: " + mayor);
        System.out.println("Numero menor: " + menor);

        sc.close();
    }
}
