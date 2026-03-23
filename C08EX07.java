package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX07 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        String nome;
        int idade, contMenor = 0, contMaior = 0, rep, somaidade;
        double soma = 0, media;

        System.out.print("Informe a quantidade de repetições: ");
        rep = teclado.nextInt();
        for (int i = 1; i <= rep; i++){
            System.out.print("Informe seu nome: ");
            nome = teclado.nextLine();
            teclado.nextLine();
            System.out.print("Informe sua idade: ");
            idade = teclado.nextInt();
            soma += idade;
            if (idade <= 12){
                contMenor++;
            } else if (idade >= 30){
                contMaior++;
            }
        }
        media = soma / rep;
        System.out.println("Alunos que tem até 12 anos: "+contMenor);
        System.out.println("Alunos maiores que 30 anos: "+contMaior);
        System.out.println("Média das idades: "+media);
    }
}
