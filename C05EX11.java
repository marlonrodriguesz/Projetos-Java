package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int numerocheeque, banco, agencia, sequencial;
        System.out.print("Informe o número de cheque do banco: ");
        numerocheeque = teclado.nextInt();
        banco = numerocheeque/1000000;
        agencia = (numerocheeque /1000) %1000;
        sequencial = numerocheeque %1000;
        System.out.println("Banco: "+banco);
        System.out.println("Agência: "+agencia);
        System.out.println("Sequencial: "+sequencial);
        teclado.close();
    }
}
