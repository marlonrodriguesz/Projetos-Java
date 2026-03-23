package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int producaoBolas, bolasComDefeito, meses;
        double precoCaixa, aluguelMensal;

        // Solicita as entradas do usuário
        System.out.print("Informe a quantidade de bolas produzidas: ");
        producaoBolas = teclado.nextInt();

        System.out.print("Informe a quantidade de bolas com defeito: ");
        bolasComDefeito = teclado.nextInt();

        System.out.print("Informe o preço unitário da caixa de papelão: ");
        precoCaixa = teclado.nextDouble();

        System.out.print("Informe o valor do aluguel mensal do galpão: ");
        aluguelMensal = teclado.nextDouble();

        System.out.print("Informe a quantidade de meses até a Copa: ");
        meses = teclado.nextInt();

        final int BOLAS_POR_CAIXA = 10;
        final int CAIXAS_POR_GALPAO = 850;

        int bolasParaEmbalar = producaoBolas - bolasComDefeito;


        double quantidadeDeCaixas = Math.ceil((double) bolasParaEmbalar / BOLAS_POR_CAIXA);
        double custoEmbalagem = quantidadeDeCaixas * precoCaixa;


        double quantidadeDeGalpoes = Math.ceil(quantidadeDeCaixas / CAIXAS_POR_GALPAO);
        double custoEstocagem = quantidadeDeGalpoes * aluguelMensal * meses;

        double custoTotal = custoEmbalagem + custoEstocagem;

        System.out.printf("Custo de Embalagem: R$ %.2f%n", custoEmbalagem);
        System.out.printf("Custo de Estocagem: R$ %.2f%n", custoEstocagem);
        System.out.println("------------------------");
        System.out.printf("Custo Total: R$ %.2f%n", custoTotal);

        teclado.close();
    }
}
