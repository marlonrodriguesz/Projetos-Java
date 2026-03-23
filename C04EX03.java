package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C04EX03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        float XXX;
        System.out.print("Informe o limite 1 de poluentes: ");
        int xxx = teclado.nextInt();

        System.out.print("Informe o limite 2 de poluentes: ");
        int xxx2 = teclado.nextInt();

        System.out.print("Informe o valor da multa até o limite 1 (R$): ");
        double multa1 = teclado.nextDouble();

        System.out.print("Informe o valor da multa entre os limites (R$): ");
        double multa2 = teclado.nextDouble();

        System.out.print("Informe o valor da multa por poluente acima do limite 3 (R$): ");
        double multaExtra = teclado.nextDouble();
        System.out.println("\nQuantidade de Poluente Emitido x Valor da Multa");
        System.out.println("---------------------------------------------------");
        System.out.printf("Até %d multa de R$ %.2f%n", xxx,multa1);
        System.out.printf("Entre %d e %d multa de R$ %.2f%n", xxx,xxx2,multa2);
        System.out.printf("Acima de %d multa de R$ %.2f por poluente emitido%n", xxx2,multaExtra);

    }
}

