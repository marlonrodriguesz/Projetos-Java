package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C09EX02 {
    public static void main(String[] args) {
        double serieD = 0;
        double num, den;
        for (int aux = 1; aux <= 100; aux++){
            num = aux;
            den = Math.pow(aux, 2) + aux - 1;
            serieD += num / den;
        }
        System.out.println(serieD);
    }
}
