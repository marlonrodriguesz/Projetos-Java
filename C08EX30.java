package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX30 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int n;
        double x;
        System.out.print("Informe o valor de X: ");
        x = teclado.nextInt();
        System.out.print("Informe o valor de N: ");
        n = teclado.nextInt();
        double S = Math.log(x);
        for(int i = 1; x <= n; x++){
           S += Math.pow(x,i)/i;
           int s = (int) S;
            System.out.print(s);
        }
    }
}
