package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C07EX02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int nota1, nota2, nota3;
        int notaFinal;
        String nomeAluno;
        System.out.print("Informe o nome do aluno: ");
        nomeAluno = teclado.nextLine();
        System.out.print("Informe a nota 1: ");
        nota1 = teclado.nextInt();
        System.out.print("Informe a nota 2: ");
        nota2 = teclado.nextInt();
        System.out.print("Informe a nota 3: ");
        nota3 = teclado.nextInt();

        //Cálculo das Médias:
        notaFinal = (nota1 + nota2 + nota3) /3;

        //Uso do Switch:

        switch (notaFinal){
            case 1: case 2: case 3: case 4:
                System.out.println("O seu conceito é 'E'");
                break;
            case 5: case 6:;
                System.out.println("Seu conceito é 'D'");
                break;
            case 7:
                System.out.println("Seu conceito é 'C'");
                break;
            case 8:
                System.out.println("Seu conceito é 'B'");
                break;
            case 9: case 10:
                System.out.println("Seu conceito é 'A'");
                break;
            default:
                System.out.println("Não foi possível identificar o valor");
                break;
        }
        teclado.close();
    }
}
