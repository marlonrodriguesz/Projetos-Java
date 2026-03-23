package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C07EX03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int dias;
        double imposto, multa;
        System.out.print("Qual o valor do imposto a ser pago: ");
        imposto = teclado.nextDouble();
        System.out.print("Quantos dias de atraso: ");
        dias = teclado.nextInt();

        switch (dias) {

            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                multa = 0;
                break;


            case 6:
            case 7:
            case 8:
                multa = imposto * 0.02;
                break;

            case 9:
            case 10:
                multa = imposto * (0.10 + 0.005 * dias);
                break;


            default:
                if (dias > 10) {
                    multa = imposto * 1.5 + dias * 1.0;
                } else {
                    multa = 0;
                }
                break;
        }
        System.out.println("Imposto: R$" + imposto);
        System.out.println("Dias de atraso: " + dias);
        System.out.println("Multa a pagar: R$" + multa);
        teclado.close();
    }
}
