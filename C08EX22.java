package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX22 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int numInt, divisor = 0;
        System.out.print("Informe um número inteiro maior que 0: ");
        numInt = teclado.nextInt();
        for (int primo = 1; primo <= numInt; primo++) {
            if (numInt % primo == 0)
                divisor++;
        }
        if (divisor == 2) {
            System.out.println("O número é primo");
        } else {
            System.out.println("O número não é primo");
        teclado.close();
        }
    }
}
