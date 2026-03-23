package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double salario, liquido, impostoRenda;
        int numdependente;
        System.out.print("Informe seu salário: ");
        salario = teclado.nextDouble();
        System.out.print("Informe o número de dependentes: ");
        numdependente = teclado.nextInt();
        liquido = salario - (numdependente * 60);
        impostoRenda = liquido * 15/10;
        System.out.println("liquido: "+liquido);
        System.out.println("Imposto de Renda: "+impostoRenda);
        teclado.close();
    }
}
