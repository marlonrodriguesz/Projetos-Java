package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C09EX03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double serie = 0, num, den;
        int rep;
        System.out.print("Informe a quantidade de repetições: ");
        rep = teclado.nextInt();

        for (int aux = 1; aux <= rep; aux ++){
            num = 1 + Math.sqrt(aux *4);
            den = aux * 3;
            serie += num / den;
        }
        System.out.print(serie);
    }
}
