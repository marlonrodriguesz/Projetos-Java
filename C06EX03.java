package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double vendas, salario, comissao;
        System.out.print("Digite o valor mensal de suas vendas: ");
        vendas = teclado.nextDouble();

        if (vendas <= 1000)
            comissao = 0;

        else
            if (vendas <= 10000)
                comissao = vendas * 0.1;

            else
                comissao = 1.000;
        System.out.println("Salário: "+240+ comissao);
        teclado.close();
    }
}
