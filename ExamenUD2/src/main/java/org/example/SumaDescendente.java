package org.example;

import java.util.Random;

public class SumaDescendente {
    public static void main(String[] args) {
        Random random = new Random();

        int numero = random.nextInt(500, 100000) + 1;
        System.out.println("Suma descendente del número generado: " + numero);

        String numerando = String.valueOf(numero);
        int total = 0;

        for(int i = 0; i < numerando.length(); i++){
            String explicacion = numerando.substring(i);
            total +=  Integer.parseInt(explicacion);
            System.out.print(explicacion + " + " );
        }
        System.out.print("= " + total);



    }
}
