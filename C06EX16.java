package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX16 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int faltas, idade;
        double notas, prova1,
                prova2, prova3, trabalho;
        double peso1, peso2, notaFinal;
        double menornota, medianotas;
        String resultadoFinal;

        System.out.print("Informe a quantidade de faltas do aluno: ");
        faltas = teclado.nextInt();

        System.out.print("Informe a idade do aluno: ");
        idade = teclado.nextInt();

        System.out.print("Informe a nota da prova 1 do aluno: ");
        prova1 = teclado.nextDouble();

        System.out.print("Informe a nota da prova 2 do aluno: ");
        prova2 = teclado.nextDouble();

        System.out.print("Informe a nota da prova 3 do aluno: ");
        prova3 = teclado.nextDouble();

        System.out.print("Informe a nota do trabalho do aluno: ");
        trabalho = teclado.nextDouble();




        if (faltas < 5) {
            peso1 = 3;
        } else if (faltas >= 6 && faltas <=10) {
            peso1 = 2;
        } else {
            peso1 = 1;
        }

        if (idade <= 17){
            peso2 = 1;
        } else if (idade > 18 && idade <= 50){
            peso2 = 2;
        } else {
            peso2 = 3;
        }
        menornota = Math.min(Math.min(prova1, prova2), prova3);
        medianotas = (prova1 + prova2 + prova3 - menornota) / 2;
        notaFinal = (medianotas * peso1) + (trabalho * peso2);
        
        if (notaFinal <=50){
            resultadoFinal = "Reprovado";
        } else if (notaFinal > 50 || notaFinal <= 70) {
            resultadoFinal = "Regular";
        } else if (notaFinal > 70 || notaFinal <= 80) {
            resultadoFinal = "Bom";
        } else if (notaFinal > 80 || notaFinal <= 90) {
            resultadoFinal = "Muito bom";
        }else {
            resultadoFinal = "Excelente";
        }
        System.out.printf("Nota Final: %.2f%n", notaFinal);
        System.out.println("Resultado: " + resultadoFinal);
        teclado.close();
    }
}
