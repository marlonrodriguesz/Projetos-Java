package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int setsEqui1, setsEqui2,
                pontosEqui1, pontosEqui2;
        String equip1, equip2;

        System.out.print("Informe o nome da sua equipe: ");
        equip1 = teclado.next();

        System.out.print("De quantos sets sua equipe ganhou: ");
        setsEqui1 = teclado.nextInt();

        System.out.print("Informe o nome da sua equipe: ");
        equip2 = teclado.next();

        System.out.print("De quantos sets a sua equipe ganhou: ");
        setsEqui2 = teclado.nextInt();

        if (setsEqui1 == 3) {
            if (setsEqui2 <= 1) {
                pontosEqui1 = 3;
                pontosEqui2 = 0;
            } else {
                pontosEqui1 = 2;
                pontosEqui2 = 1;
            }
        } else {
            if (setsEqui1 <= 1) {
                pontosEqui1 = 0;
                pontosEqui2 = 3;
            } else {
                pontosEqui1 = 1;
                pontosEqui2 = 2;
            }
        }
        System.out.println("RESULTADO DA PARTIDA");
        System.out.println("Pontos " +equip1+": "+pontosEqui1);
        System.out.println("Pontos "+equip2+": "+pontosEqui2);
    }
}

