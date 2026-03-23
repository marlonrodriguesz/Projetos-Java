package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;

public class C08EX25 {
    public static void main(String[] args) {
        for (int repeticao =1; repeticao <=10; repeticao++) {
            for (int aux2=1; aux2<=10; aux2++) {
                for (int aux=1; aux<=aux2; aux++)
                    System.out.print("*");
                System.out.println();
            }
            for (int aux2=10; aux2>=1; aux2--) {
                for (int aux=1; aux<=aux2; aux++)
                    System.out.print("*");
                System.out.println();

            }
        }
    }
}