package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
public class C04EX01 {
    public static void main(String[] args) {
        String nome, nomeMeio, sobreNome;
        int idade;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe seu nome");
        nome = teclado.nextLine();
        System.out.println("Informe seu nomeMeio");
        nomeMeio = teclado.nextLine();
        System.out.println("Informe seu sobrenome");
        sobreNome = teclado.nextLine();
        System.out.println("Informe sua idade");
        idade = teclado.nextInt();
        System.out.println(sobreNome + "," + nome + " "+ nomeMeio);
        System.out.println("Idade: " + idade + " anos ");
        teclado.close();
    }
}