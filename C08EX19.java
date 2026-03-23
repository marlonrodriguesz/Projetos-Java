package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX19 {
    public static void main(String[] args) {

        int quadrado, soma = 0;

        for (int i = 1; i <= 100; i++) {
            quadrado = i * i;
            soma += quadrado;
            System.out.println(quadrado);
        }
        System.out.println(soma);
    }
}

