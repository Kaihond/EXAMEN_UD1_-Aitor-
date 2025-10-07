package org.example;

import java.util.Scanner;

public class Leysin {

    static void main() {

        Scanner teclado = new Scanner(System.in);

        boolean repetir = false;
        int edad = 0;

        do {
            try {
                System.out.println("Introduce la edad del comprador");
                edad = teclado.nextInt();
                repetir = false;
            } catch (Exception err) {
                System.out.println("El formato introducido no es correcto");
                repetir = true;
            }
            teclado.nextLine();
        } while (repetir == true);

        if (edad > 20) {
            System.out.println("Mostrar todo tipo de alcohol");
        } else if (edad == 18) {
            System.out.println("Sólo fermentadas (cervezas y vino)");
        } else {
            System.out.println("Consumo no permitdo");
        }
    }
}