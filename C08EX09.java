package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX09 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double mediaIdadeM, mediaIdadeF, somaIdadeF = 0, somaIdadeM = 0;
        int idade, rep, contadorF = 0, contadorM = 0;
        String nome;
        char sexo;
        System.out.print("Informe a quantidade de repetições: ");
        rep = teclado.nextInt();

        for (int i = 1; i <= rep; i++) {
            System.out.print("Informe o seu nome: ");
            nome = teclado.nextLine();
            teclado.nextLine();
            System.out.print("Informe a sua idade: ");
            idade = teclado.nextInt();
            System.out.println("Informe seu sexo 'F' feminino, 'M' Masculino: ");
            sexo = teclado.next().charAt(0);
            sexo = Character.toUpperCase(sexo);
            teclado.nextLine();

            switch (sexo) {
                case 'F' -> {
                    somaIdadeF += idade;
                    contadorF++;
                }
                case 'M' -> {
                    somaIdadeM += idade;
                    contadorM++;
                }
            }

        }
        mediaIdadeF = somaIdadeF / contadorF;
        mediaIdadeM = somaIdadeM / contadorM;
        System.out.println("Média idade homens: " + mediaIdadeM);
        System.out.println("Média idade mulheres: " + mediaIdadeF);
        teclado.close();
    }
}
