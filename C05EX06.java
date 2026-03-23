package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double a, b, c, x, y, retaR, pontoP, distancia;
        System.out.print("Digite o valor de a: ");
        a = teclado.nextDouble();
        System.out.print("Digite o valor de b: ");
        b = teclado.nextDouble();
        System.out.print("Digite o valor de c: ");
        c = teclado.nextDouble();
        System.out.print("Digite o valor de x: ");
        x = teclado.nextDouble();
        System.out.print("Digite o valor de y: ");
        y = teclado.nextDouble();
        distancia = Math.abs (a * x + b * y + c) /Math.sqrt(Math.pow(a,2)+(Math.pow(b,2)));
        System.out.println("Distancia: "+distancia);
        teclado.close();
    }
}
