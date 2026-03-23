package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C09EX04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int rep;
        double serie = 0, num, den;
        System.out.print("Informe a quantidade de repetições: ");
        rep = teclado.nextInt();

        for (int aux = 1; aux <= rep; aux++){
            num = ((aux * 4) - 3) * ((aux * 4) - 2);
            den = ((aux * 4) - 1) * (aux * 4);
            serie +=(num / den);
        }
        serie = Math.sqrt(serie);
        System.out.println(serie);
    }
}
