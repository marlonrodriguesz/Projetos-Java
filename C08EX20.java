package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;

public class C08EX20 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n, soma = 0;
        int termo = 1;
        System.out.print("Informe a quantidade de termos: ");
        n = teclado.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println(termo);
            soma += termo;
            termo *= 2;
        }
        System.out.println(soma);
    }
}
