package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues


//Faça um programa para ler a nota final e o total de faltas de todos os 50 alunos de uma disciplina.
// A cada aluno lido o programa deverá verificar e informar se o aluno foi APROVADO ou REPROVADO.
// Se o aluno tiver obtido nota igual ou superior a 65 e não tiver faltado a mais de 16 aulas ele foi aprovado, senão ele foi reprovado.
//Observação: Interrompa as repetições se o usuário digitar -1 na nota final
import java.util.Scanner;
public class C08EX02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double notaFinal, falta;

        for(int i = 1; i <= 50; i++){
            System.out.print("Informe a nota final do aluno: ");
            notaFinal = teclado.nextDouble();
            if(notaFinal == -1)
                break;
            System.out.print("Informe quantas faltas o aluno obteve: ");
            falta = teclado.nextDouble();
            if(notaFinal >= 65 && falta <= 16){
                System.out.println("Aluno Aprovado");
            } else {
                System.out.println("Aluno Reprovado");
            }
        }
        teclado.close();
    }
}
