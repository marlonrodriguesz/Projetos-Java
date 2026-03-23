package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //respostas
        boolean[] respostas = new boolean[9];
        System.out.println("Responda com V (verdadeiro) ou F (falso):");

        //perguntas
        System.out.print("1. Você tem curso técnico de programação? ");
        respostas[0] = scanner.next().equalsIgnoreCase("V");
        System.out.print("2. Você tem curso superior de programação? ");
        respostas[1] = scanner.next().equalsIgnoreCase("V");
        System.out.print("3. Você tem menos de 3 anos de experiência em programação? ");
        respostas[2] = scanner.next().equalsIgnoreCase("V");
        System.out.print("4. Você se considera uma pessoa criativa? ");
        respostas[3] = scanner.next().equalsIgnoreCase("V");
        System.out.print("5. Você prefere liderar a ser liderado? ");
        respostas[4] = scanner.next().equalsIgnoreCase("V");
        System.out.print("6. Você prefere trabalhar sozinho a trabalhar em equipe? ");
        respostas[5] = scanner.next().equalsIgnoreCase("V");
        System.out.print("7. Você é autodidata (aprende sozinho)? ");
        respostas[6] = scanner.next().equalsIgnoreCase("V");
        System.out.print("8. Você aceitaria uma remuneração inicial de R$1500? ");
        respostas[7] = scanner.next().equalsIgnoreCase("V");
        System.out.print("9. Você só aceitaria trabalhar em escritórios dentro da grande BH? ");
        respostas[8] = scanner.next().equalsIgnoreCase("V");

        //regras
        boolean temCursoTecnico = respostas[0];
        boolean temCursoSuperior = respostas[1];
        boolean temMenos3AnosExp = respostas[2];
        boolean aceitaLiderar = respostas[4];
        boolean aceitaSalarioBaixo = respostas[7];
        boolean regra1 = (temCursoTecnico || temCursoSuperior); // Pelo menos um dos cursos
        boolean regra1_extra = temCursoTecnico && !temMenos3AnosExp; // Técnico com mais de 3 anos
        boolean regra2_extra = !(aceitaLiderar && aceitaSalarioBaixo); // Se lidera, não pode aceitar salário baixo

        //validação
        boolean apto = true;
        if (!respostas[3]) apto = false;               // Criatividade (4)
        if (respostas[5]) apto = false;                // Trabalhar sozinho (6)
        if (!respostas[6]) apto = false;               // Não autodidata (7)
        if (respostas[8]) apto = false;                // Só aceita BH (9)
        if (!regra1 && !regra1_extra) apto = false;    // Cursos/experiência
        if (!regra2_extra) apto = false;               // Liderar + salário baixo

        //resultado se foi aprovado ou nao
        System.out.println("\nResultado: " + (apto ? "APTO para a vaga!" : "NÃO está apto para a vaga."));
    }
}

