package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double capitalApli, numDias, taxaDiaria, taxadiariadecimal,
                 percentualIR, rendimento, impostoRenda, valorPresgate;



        System.out.print("Informe o capital aplicado: ");
        capitalApli = teclado.nextDouble();
        System.out.print("Informe o número de dias em que ficou aplicado: ");
        numDias = teclado.nextDouble();
        System.out.print("Informe a taxa diária: ");
        taxaDiaria = teclado.nextDouble();

        taxadiariadecimal = taxaDiaria /100;
        percentualIR = 0.15;

        rendimento = capitalApli * taxadiariadecimal * numDias;
        impostoRenda = percentualIR * rendimento;
        valorPresgate = capitalApli + rendimento - impostoRenda - 10;

        System.out.printf("Seu valor para resgate é: R$ %.2f%n ",valorPresgate);
        teclado.close();
    }
}
