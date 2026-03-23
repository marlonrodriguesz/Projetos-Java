package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX21 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numInt;
        boolean primo;
        System.out.print("Digite um número inteiro: ");
        numInt = teclado.nextInt();
        if (numInt <= 0) {
            System.out.println("O número deve ser maior que 0");
        } else {
            primo = true;
        }
        for (int i = 2; i <= numInt; i++) {
            if (numInt % i == 0) {
                primo = false;
            }
        }
        teclado.close();
    }
}
