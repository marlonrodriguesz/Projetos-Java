package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX17 {
    public static void main(String[] args) {
        for(int x = 3; x <= 12; x++){
            double fx = Math.sqrt(Math.pow(x,2)-3);
            System.out.printf("\nx=%d   \nf(x)= %.4f\n",x,fx);
        }
    }
}
