package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int digitos, d1, d2, d3, d4, d5;
        System.out.print("Informe um valor de 5 digitos: ");
        digitos = teclado.nextInt();
        d1 = digitos /10000;
        d2 = digitos /1000 %10;
        d3 = digitos %1000/100;
        d4 = digitos %100/10 ;
        d5 = digitos %10;
        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);
        System.out.println(d4);
        System.out.println(d5);
    }
}