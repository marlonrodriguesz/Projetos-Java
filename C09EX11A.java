package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;

public class C09EX11A {
    public static void main(String[] args) {

        double num , den, serie = 1;
        for (int aux = 1; aux <= 100; aux++) {
            num = aux + ((aux * 7) - 6);
            den = Math.pow(4, aux - 1);
            serie += num / den;
        }
        serie = Math.cbrt(serie);

        System.out.print("Valor da Série = " + serie);

    }
}
