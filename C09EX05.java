package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C09EX05 {
    public static void main(String[] args) {
        double serie = 0, num, den;
        for (int aux = 1; aux <= 10; aux++){
            num = ((aux - 1) * 2) + aux * 3;
            den = aux * 6 + 1;
            serie += (num / den);
        }
        serie *= 5;
        System.out.print(serie);
    }
}
