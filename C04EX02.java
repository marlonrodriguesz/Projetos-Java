package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C04EX02 {
    public static void main(String[] args) {
String nome, CPF, identidade, titulodeEleitor, carteiradeMotorista, nomedaEmpresa;
double salario;
Scanner teclado = new Scanner(System.in);

    System.out.println("Escreva seu nome: ");
    nome = teclado.nextLine();
    System.out.println("Escreva seu cpf: ");
    CPF = teclado.nextLine();
        System.out.print("Escreva seu RG: ");
        identidade = teclado.nextLine();
        System.out.print("Escreva seu titulo de eleitor: ");
        titulodeEleitor = teclado.nextLine();
        System.out.print("EScreva sua carteira de motorista: ");
        carteiradeMotorista = teclado.nextLine();
        System.out.print("digite o nome da empresa");
        nomedaEmpresa = teclado.nextLine();
        System.out.println("Coloque o valor do salario: ");
        salario = teclado.nextDouble();

        System.out.println("FICHA FUNCIONAL DE: "+nome+"\n\nDocumentos:\nCPF: "+CPF+
                "\nCartira de identidade: "+identidade+
                "\nTítulo de eleitor: "+titulodeEleitor+
                "\nCarteira de motorista: "+carteiradeMotorista+
                "\nEmpresa: "+nomedaEmpresa+
                "\nSalário: R$"+salario);
        teclado.close();
    }
}
