package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C07EX01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int acertos, premio;
        String nome;
        System.out.print("Informe o seu nome: ");
        nome = teclado.nextLine();
        System.out.print("Informe a quantidade de jogos que você acertou: ");
        acertos = teclado.nextInt();

        switch (acertos) {
            case 1: case 2: case 3: case 4: case 5:
                System.out.println("Não ganhou nenhum premio");
                break;
            case 6: case 7: case 8: case 9: case 10:
                System.out.println("Você ganhou outro cartão");
                break;
            case 11:
                System.out.println("Você ganhou o prêmio de R$ 100,00");
                break;
            case 12:
                System.out.println("Você ganhou o prêmio de R$ 1.000,00");
                break;
            case 13:
                System.out.println("Você ganhou o prêmio de R$ 50.000,00");
                break;
            default:
                System.out.println("Inválido");
                break;
        }
        teclado.close();

    }
}
