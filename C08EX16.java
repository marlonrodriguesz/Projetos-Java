package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX16 {
    public static void main(String[] args) {
        double media, cont = 0;
        int soma = 0;
        for (int divisor = 1000; divisor <= 2000; divisor++){
            if (divisor % 2 != 0){
                soma+=divisor;
                cont++;
            }
        }
        media = soma / cont;
        System.out.printf("Média dos números impares: %.0f",media);
    }
}
