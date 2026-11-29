/**
 * @author Steven Alexander Cabrera Guzman
 */
package tarea.de.control08;

import java.util.Scanner;

public class TareaDeControl08 {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String clave;

        do {
            System.out.print("Contrasenia: ");
            clave = sc.nextLine();
        } while (!clave.equals("java2026"));

        System.out.println("Acceso concedido.");

        sc.close();
    }
}
