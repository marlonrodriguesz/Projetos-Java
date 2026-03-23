package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;

public class C09EX01 {
    public static void main(String[] args) {
        double num, den, serie=0;
        for (int aux=1; aux<=37; aux++) {
            num = (38 - aux) * (39 - aux) ;
            den = aux;
            serie += num / den;
        }

        System.out.print("Valor da Série = "+serie);
    }
}