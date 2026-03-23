package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX14 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        String simbolo;
        int n;
        System.out.print("Informe um simbolo: ");
        simbolo = teclado.next();
        System.out.print("Informe um número entre 1 e 20: ");
        n = teclado.nextInt();

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                System.out.print(" "+simbolo);
            }
            System.out.println();
        }
    }
}
