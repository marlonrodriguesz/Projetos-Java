package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import javax.swing.*;
import java.util.Scanner;

public class C08EX11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int contadorMUlherLoiraOlhoAzul = 0;
        double maiorSalarioHomens = 0;
        double menorSalarioHomens = 0;
        double maiorSalario = 0;
        String nomeMaiorSalario = "";


        String[] botoesSexo = {"MASCULINO", "FEMININO"};
        String[] botoesEstadocivil = {"SOLTEIRO", "CASADO", "OUTROS"};
        String[] botoesOlhos = {"AZUL", "CASTANHO", "PRETO", "OUTROS"};
        String[] botoesCabelo = {"LOIRO", "PRETO", "CASTANHO", "RUIVO"};
        String[] botoesEscolaridade = {"Analfabeto", "Ensino Fundamental", "Ensino Médio", "Ensino Superior completo"};

        for (int aux = 1; aux <= 50; aux++) {
            String nome = JOptionPane.showInputDialog(null,
                    "Informe seu nome: ", "aula de java",
                    JOptionPane.QUESTION_MESSAGE);

            String idade = JOptionPane.showInputDialog(null,
                    "Informe sua idade: ",
                    "aula de java",
                    JOptionPane.QUESTION_MESSAGE);
            int idade1 = Integer.parseInt(idade);

            Object sexo = JOptionPane.showOptionDialog(null,
                    "Informe seu sexo:",
                    "aula de java: ", 0, JOptionPane.QUESTION_MESSAGE,
                    null, botoesSexo, "MASCULINO");

            Object estadoCivil = JOptionPane.showOptionDialog(null,
                    "Informe seu estado civil ",
                    "aula de java", 0, JOptionPane.QUESTION_MESSAGE, null,
                    botoesEstadocivil, "solteiro");

            Object corOlhos = JOptionPane.showOptionDialog(null,
                    "Informe a cor do seus olhos:  ",
                    "aula de java", 0, JOptionPane.QUESTION_MESSAGE, null,
                    botoesOlhos, "AZUL");

            Object corCabelo = JOptionPane.showOptionDialog(null,
                    "Informe a cor do seu cabelo ",
                    "aula de java", 0, JOptionPane.QUESTION_MESSAGE, null,
                    botoesCabelo, "LOIRO");

            String salario = JOptionPane.showInputDialog(null,
                    "Informe seu salario",
                    "aula de java", JOptionPane.QUESTION_MESSAGE);
            double salario1 = Double.parseDouble(salario);

            Object escolaridade = JOptionPane.showOptionDialog(null,
                    "Informe sua escolaridade ",
                    "aula de java", 0, JOptionPane.QUESTION_MESSAGE, null,
                    botoesEscolaridade, "Analfabeto");

            if (sexo.equals("FEMININO")
                    && corCabelo.equals("LOIRO")
                    && corOlhos.equals("AZUL") && idade1 >= 18 && idade1 <= 25
                    && salario1 > 10.000
                    && escolaridade.equals("Ensino Superior completo")) ;
            {
                contadorMUlherLoiraOlhoAzul++;
            }
            if (aux == 1 || salario1 > maiorSalario) {
                maiorSalario = salario1;
                nomeMaiorSalario = nome;
            }
            if (sexo.equals("MASCULINO")){
                if (salario1 > maiorSalarioHomens) {
                    maiorSalarioHomens = salario1;
                }
                if(salario1 < menorSalarioHomens){
                    menorSalarioHomens = salario1;
                }
                double diferencaSalario = maiorSalarioHomens - menorSalarioHomens;

                JOptionPane.showMessageDialog(null,
                        "Quantidade de mulheres: " + contadorMUlherLoiraOlhoAzul + "" +
                                "\nNome da Pessoa com Maior Salário" + nomeMaiorSalario+ "\n" + "Diferença de salários dos homens: "+diferencaSalario);
            }
        }
    }
}