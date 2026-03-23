package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues


import java.util.Scanner;

public class C08EX13 {
    public static void main(String[] args) {
        C08EX13.class.getResourceAsStream("exercicio.txt");
        Scanner teclado = new Scanner(System.in);

        String exercicio, nomeCidade, cidadeMenorPopulacao = "";
        int totalCidadesMais1Milhao = 0;
        int totalCidadesMaisMulheres = 0;
        int menorPopulacao = Integer.MAX_VALUE;

        for (int i = 1; i <= 5; i++) {

            nomeCidade = teclado.nextLine();
            int populacao = teclado.nextInt();
            int eleitores = teclado.nextInt();
            int homens = teclado.nextInt();
            int mulheres = teclado.nextInt();

            if (homens + mulheres != populacao) {
                System.out.println("Diferença detectada em " + nomeCidade);
            }

            double perc = (eleitores * 100.0) / populacao;
            System.out.printf("%s - Percentual de eleitores: %.2f%%%n", nomeCidade, perc);

            if (populacao > 1000000) totalCidadesMais1Milhao++;
            if (mulheres > homens) totalCidadesMaisMulheres++;

            if (populacao < menorPopulacao) {
                menorPopulacao = populacao;
                cidadeMenorPopulacao = nomeCidade;
            }
        }


        System.out.println("\nTotal de cidades com população > 1 milhão: " + totalCidadesMais1Milhao);
        System.out.println("Total de cidades com mais mulheres: " + totalCidadesMaisMulheres);
        System.out.println("Cidade com menor população: " + cidadeMenorPopulacao + " (" + menorPopulacao + ")");

    }
}

