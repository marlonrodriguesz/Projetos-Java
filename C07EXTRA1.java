package Etapa1;

import java.util.Scanner;
public class C07EXTRA1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int contador = 0;

        System.out.println("INVESTIGAÇÃO");

        System.out.print("Telefonou para a vítima?");
        String per1 = teclado.nextLine();
        if (per1.equalsIgnoreCase("sim"))contador++;

        System.out.print("Esteve no local do crime?");
        String per2 = teclado.nextLine();
        if (per2.equalsIgnoreCase("sim"))contador++;

        System.out.print("Mora perto perto da vítima? ");
        String per3 = teclado.nextLine();
        if (per3.equalsIgnoreCase("sim"))contador++;

        System.out.print("Devia para a vítima? ");
        String per4 = teclado.nextLine();
        if (per4.equalsIgnoreCase("sim"))contador++;

        System.out.print("Já trabalhou com a vítima? ");
        String per5 = teclado.nextLine();
        if (per5.equalsIgnoreCase("sim"))contador++;

        if (contador == 2) {
            System.out.println("Suspeito");
        } else if (contador == 3 || contador == 4) {
            System.out.println("Cúmplice");
        } else if (contador == 5) {
            System.out.println("Assasino");
        } else if (contador == 0) {
            System.out.println("Inocente");
        }
        teclado.close();
    }
}
