package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double x, fx;
        System.out.println("Digite o valor de X: ");
        x = teclado.nextDouble();
        fx = Math.pow(x,3) + 4 * x + 10;
        System.out.println("O valor de f(x) = "+fx);
    }
}
