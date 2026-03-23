package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX18 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.print("Informe um número inteiro: ");
        int inteiro = teclado.nextInt();
        for (int aux = 1; aux <= 9; aux++) {
             int tabuada = aux * inteiro;
            System.out.println(tabuada);
        }
    }
}