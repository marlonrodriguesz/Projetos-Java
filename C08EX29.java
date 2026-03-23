package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX29 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        long resultado = 1;
        int x, y;
        System.out.print("Informe o valor de X: ");
        x = teclado.nextInt();
        System.out.print("Informe o valor de Y: ");
        y = teclado.nextInt();

        for (int exp = 1; exp <= y; exp++){
            resultado += x;
        }
        System.out.println(x+"^" +y+ " = "+resultado);
        teclado.close();
    }
}
