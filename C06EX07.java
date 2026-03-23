package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX07 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double salario, plliquido, plbruto, impostorenda;
        System.out.print("Informe o valor do seu salário: ");
        salario = teclado.nextDouble();
        if (salario <= 300) {
            plbruto = 500 + (salario * 0.70);
        } else if (salario <= 1000) {
            plbruto = 200 + (salario * 0.5);
        }
        else {
            plbruto = salario * 0.3;
        }
        impostorenda = plbruto * 0.25;
        plliquido = plbruto - impostorenda;

        System.out.printf("PL Líquido: R$ %.2f\n", plliquido);
        teclado.close();
    }
}