
package calificaciones;

import java.util.Scanner;

public class Calificaciones {

    public static void main(String[] args) {
  Scanner entrada = new Scanner(System.in);

        double nota;

        System.out.print("Ingrese la nota: ");
        nota = entrada.nextDouble();

        if (nota >= 7) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }

        entrada.close();
    }
}