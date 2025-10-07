package org.example;

import java.util.Scanner;

public class Delegados {

    static void main() {

        int votos_candidato1 = 0;
        int votos_candidato2 = 0;

        do{
            Scanner teclado = new Scanner(System.in);

            boolean repetir = false;

            String candidato1 = "";

                try {
                    System.out.println("Introduce el nombre del candidato 1");
                    candidato1  = teclado.next();

                } catch (Exception err) {
                    System.out.println("El formato introducido no es correcto");
                    return;
                }

                try {
                    System.out.println("Votos para " + candidato1);
                    votos_candidato1 = teclado.nextInt();

                }catch (Exception err){
                    System.out.println("El formato introducido no es correcto");
                    return;
                }

            int estudiantes_clase = 25;

            String candidato2 = "";

                try {
                    System.out.println("Introduce el nombre del candidato 2");
                    candidato2 = teclado.next();

                } catch (Exception err) {
                    System.out.println("El formato introducido no es correcto");
                    return;
                }

                try {
                    System.out.println("Votos para " + candidato2);
                    votos_candidato2 = teclado.nextInt();

                } catch (Exception err) {
                    System.out.println("El formato introducido no es correcto");
                    return;
                }

            int votos_blanco = 0;

                try {
                    System.out.println("Votos en blanco");
                            votos_blanco = teclado.nextInt();

                } catch (Exception err) {
                    System.out.println("El formato introducido no es correcto");
                    return;
                }

            int total_votos = (votos_candidato1+votos_candidato2+votos_blanco);
            System.out.println("Total de votos " + total_votos);

            if (total_votos > 25){
                System.out.println("ERROR. No pueden votar más personas " + (total_votos) + " que estudiantes tiene la clase " + (estudiantes_clase));
                return;
            }
        }while (votos_candidato1==votos_candidato2);

    }
}
