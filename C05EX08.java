package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double valordeS, A, R;
        System.out.print("Informe o valor de S: ");
        valordeS = teclado.nextDouble();
        System.out.print("Informe o valor de A (ângulo): ");
        A = teclado.nextDouble();
        R = Math.sqrt((valordeS * 360/A)* 1/3.1416);
        System.out.println("Valor do Raio é: "+R);
        teclado.close();
    }
}
