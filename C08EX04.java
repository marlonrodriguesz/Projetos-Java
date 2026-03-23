package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int idade, contMaior = 0, contMenor = 0;
        String nome;

        for(int i = 1; i <= 50; i++) {
            System.out.print("Informe seu nome: ");
            nome = teclado.nextLine();
            System.out.print("Informe sua idade: ");
            idade = teclado.nextInt();
            if (idade >= 19) {
                contMaior++;
            }
            else {
                contMenor++;
            }
            teclado.nextLine();
        }
        System.out.println("ATÉ 18 ANOS: "+contMenor);
        System.out.println("ACIMA DE 18 ANOS: "+contMaior);
        teclado.close();
    }
}
