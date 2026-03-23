package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX31 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double salario, somaSalarioAdmin = 0, salarioMenor = 20000000;
        int contSalario = 0, contAdmin = 0, contOutros = 0;
        int rep;
        String cargos, nome, nomeMenor = "",cargosMenor = "";
        System.out.print("Informe a quantidade de engenheiros pesquisados: ");
        rep = teclado.nextInt();

        for (int aux = 1; aux <= rep; aux++) {
            System.out.println("Informe seu nome: ");
            nome = teclado.nextLine();

            System.out.print("Digite o código do cargo" +
                    " 'C' = Engenheiro Calculista, " +
                    "'P' = Engenheiro Projetista, " +
                    "'O' = Engenheiro de Obra, " +
                    "'A' = Engenheiro Administrador " +
                    "'X' = Outros");
            cargos = teclado.nextLine();

            System.out.print("Digite seu salário: ");
            salario = teclado.nextDouble();

            //Letra A
            if (cargos.equalsIgnoreCase("C") && salario < 2.500) {
                System.out.println("Abaixo do salário mínimo");
            }
            if (cargos.equalsIgnoreCase("P") && salario < 4.650) {
                System.out.println("Abaixo do salário mínimo");
            }
            if (cargos.equalsIgnoreCase("O") && salario < 3.200) {
                System.out.println("Abaixo do salário mínimo");
            }
            if (cargos.equalsIgnoreCase("A") && salario < 5.100) {
                System.out.println("Abaixo do salário mínimo");
            }

            // Letra B
            if (cargos.equalsIgnoreCase("C") && salario >= 2.500) {
                contSalario++;
            }
            if (cargos.equalsIgnoreCase("P") && salario >= 4.650) {
                contSalario++;
            }
            if (cargos.equalsIgnoreCase("O") && salario >= 3.200) {
                contSalario++;
            }
            if (cargos.equalsIgnoreCase("A") && salario >= 5.100) {
                contSalario++;
            }

            //Letra C
            if (cargos.equalsIgnoreCase("A")){
                contAdmin++;
                somaSalarioAdmin += salario;
            }
            if (cargos.equalsIgnoreCase("O")&& salario > 5.000){
                contOutros++;
            }
            if(aux == 1 || salarioMenor < salario){
                salarioMenor = salario;
                nomeMenor = nome;
                cargosMenor = cargos;
            }


        }
         double media = (float) somaSalarioAdmin/contAdmin;
        System.out.println(media);
        System.out.println(contSalario);
        System.out.println(contOutros);
        System.out.println(nomeMenor);
        System.out.println(salarioMenor);
        System.out.println(cargosMenor);
    }
}
