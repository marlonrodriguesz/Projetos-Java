package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX15 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        String nome, cargo, nomeCargo = "", nomeFuncionario = "", nomeMaior ="";
        int idade, cont = 0, qtdpessoas = 0;
        double salario, mediaSalario  = 0, maiorSalario = 0;

        for(int aux = 1; aux <= 100; aux++){
            System.out.print("Informe seu nome: ");
            nome = teclado.next();
            System.out.print("Informe seu cargo: ");
            cargo = teclado.next();
            System.out.print("Informe seu salario: ");
            salario = teclado.nextInt();
            System.out.print("Informe sua idade: ");
            idade = teclado.nextInt();

            if (cargo.equalsIgnoreCase("Senior")
                    && salario >= 10000
                    && idade >= 50){
                qtdpessoas++;
            }
            if (idade <= 18){
                 cont++;
                 mediaSalario += salario;
            }
            if (aux == 1 || salario > maiorSalario){
                nomeMaior = nome;
                nomeCargo = cargo;
            }
        }
        mediaSalario = mediaSalario / cont;
        System.out.println("Cargo: "+qtdpessoas+"\nMédia dos salários: "+mediaSalario+"\n Nome e cargo: "+nomeCargo+nomeMaior);
    }
}
