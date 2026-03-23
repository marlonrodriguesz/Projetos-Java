package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX07 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double X, funcao;
        System.out.print("Informe o valor de X: ");
        X = teclado.nextDouble();
        funcao = Math.sqrt(Math.pow((X /4) + 1,2) + (1/5.0) * X);
        System.out.println("Valor da função de F(x): "+funcao);
        teclado.close();
    }
}
