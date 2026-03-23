package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues


import java.util.Scanner;
public class C08EX08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double notaFinal, media,
                somaNotas = 0, contFalta = 0;
        int contMaior = 0, contMenor = 0, falta, rep, cont = 0;
        System.out.print("Informe a quantidade de repetições: ");
        rep = teclado.nextInt();

        for(int i = 1; i <= rep; i++){
            System.out.print("Informe a nota final do aluno: ");
            notaFinal = teclado.nextDouble();
            if(notaFinal == -1)
                break;
            System.out.print("Informe quantas faltas o aluno obteve: ");
            falta = teclado.nextInt();
            if(notaFinal >= 65 && falta <= 16){
                contMaior++;
                System.out.println("Aluno Aprovado");
                somaNotas += notaFinal;
                cont++;
            } else {
                System.out.println("Aluno Reprovado");
                contMenor++;
            }if (falta >16 ){
                contFalta++;
            }
        }
        media = somaNotas / cont;
        System.out.println("Média dos alunos aprovados: "+media);
        System.out.println("Quantidade de alunos com mais de 16 faltas: "+contFalta);
        teclado.close();
    }
}

