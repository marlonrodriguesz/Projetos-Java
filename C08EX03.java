package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int totalAlunos = 50;
        int aprovados = 0, reprovados = 0;
        double nota;
        int faltas;

        for (int i = 1; i <= totalAlunos; i++) {
            System.out.println("Aluno " + i + ":");
            System.out.print("Digite a nota final: ");
            nota = teclado.nextDouble();

            System.out.print("Digite o total de faltas: ");
            faltas = teclado.nextInt();

            if (nota >= 65 && faltas <= 16) {
                System.out.println("Resultado: APROVADO\n");
                aprovados++;
            } else {
                System.out.println("Resultado: REPROVADO\n");
                reprovados++;
            }
        }

        System.out.println("Total de alunos aprovados: " + aprovados);
        System.out.println("Total de alunos reprovados: " + reprovados);

        teclado.close();
    }
}

