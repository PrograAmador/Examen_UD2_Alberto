package org.example;

import java.util.Scanner;

public class PagaBronca {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("***BIENVENIDO A LA APP DE BRONCAS***");
        System.out.println("____________________________________");

        int puntuacion = 50;
        int total = 0;
        int contador = 1;
        boolean otra = true;
        do {
            System.out.println("Datos de la bronca " + contador + ": ");
            System.out.println("Selecciona la persona encargada de la bronca: ");
            System.out.println("[-]. Profes");
            System.out.println("[-]. Padre");
            System.out.println("[-]. Madre");
            System.out.println("[-]. Monitor (extraescolares)");
            System.out.println("[-]. Suegra");
            System.out.println("Otros");
            System.out.println("____________________________________");
            System.out.println("Elige una opción --> ");

            String opcion = "";
            try {
                opcion = entrada.nextLine().toLowerCase();
            }catch (Exception e){
                System.out.println("Error: entrada no valida");
            }
            switch (opcion) {
                case "profes":
                    total += puntuacion * 10;
                    contador++;
                    break;
                case "padre", "madre":
                    total += puntuacion * 100;
                    contador++;
                    break;
                case "monitor":
                    total += puntuacion * 5;
                    contador++;
                    break;
                case "suegra":
                    total += puntuacion * 1000;
                    contador++;
                    break;
                default:
                    total += puntuacion;
                    contador++;
            }
            System.out.println("Puntucacion de la bronca " + contador + ": " + total);
            System.out.println("Quiere añadir otra bronca? (S/N): ");
            System.out.println("-------------------------------------------");
            String respuesta = entrada.nextLine();
            if(respuesta.equalsIgnoreCase("n")){
                otra = false;
            }

        }while (otra);

        System.out.println("Resultados semanales: ");
        System.out.println("--------------------------------------------");
        System.out.println("Puntuación total: " + total);

        if(total > 100.000){
            System.out.println("ESTA SEMANA SIN PAGA.");
        }else if (total > 10.000 && total < 100.000){
            System.out.println("ESTA SEMANA MEDIA PAGA.");
        }else{
            System.out.println("ESTA SEMANA TE LIBRAS.");
        }

    }
}
