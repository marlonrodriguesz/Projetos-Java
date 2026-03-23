package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;

public class C08EX24 {
    public static void main(String[] args) {
        int num = 2;
        double serieE = 0;
        for (int n = 1; n <= 99; n += 2) {
            serieE = (1 / 3.0) * (Math.pow(num, n));

        }
        System.out.println("Valor da série: "+serieE);
    }
}

