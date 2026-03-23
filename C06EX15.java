package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX15 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int codigoPacote, diasPPP;
        double valorExtras, valorConta, totalSemImposto,
                imposto, valorconta, valorFixo, custoPPP, taxaImposto;
        String cidade;

        valorFixo = 0;
        custoPPP = 0;
        taxaImposto = 0;


        System.out.print("Informe o código do pacote (1-Basic, 2-Advanced, 3-Premium): ");
        codigoPacote = teclado.nextInt();

        System.out.print("Informe a quantidade de dias de consumo de canais pay-per-view: ");
        diasPPP = teclado.nextInt();

        System.out.print("Informe o valor dos serviços extras: ");
        valorExtras = teclado.nextDouble();

        System.out.print("Informe a cidade do assinante Belo Horizonte, Sao Paulo, Rio de Janeiro, Outra: ");
        cidade = teclado.nextLine();

        if (cidade.equalsIgnoreCase("Belo Horizonte")) {
            taxaImposto = 0.0;
        } else if (cidade.equalsIgnoreCase("Sao Paulo")) {
            taxaImposto = 0.01;
        } else if (cidade.equalsIgnoreCase("Rio de Janeiro")) {
            taxaImposto = 0.015;
        } else {
            taxaImposto = 0.02;
        }

        if (codigoPacote == 1) {
            valorFixo = 65.00;
            custoPPP = Math.min(diasPPP * 1.20, valorFixo);
        } else if (codigoPacote == 2) {
            valorFixo = 104.00;
            custoPPP = diasPPP * 2.10;
        } else if (codigoPacote == 3) {
            valorFixo = 137.00;

        } else {
            System.out.println("Código de pacote inválido.");
        }



        totalSemImposto = valorFixo + custoPPP + valorExtras;
        imposto = totalSemImposto * taxaImposto;
        valorConta = totalSemImposto + imposto;
        System.out.printf("Valor Total da Conta: R$ %.2f%n", valorConta);

        teclado.close();
    }
}
