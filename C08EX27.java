package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;

public class C08EX27 {
    public static void main(String[] args) {

            int limite = 7;
            for (int i = 0; i <= limite; i++) {
                int qtd = (int) Math.pow(2, i);
                for (int j = 0; j < qtd; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int i = limite - 1; i >= 0; i--){
                int qtd = (int)Math.pow(2,i);
                for(int j = 0; j < qtd; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
