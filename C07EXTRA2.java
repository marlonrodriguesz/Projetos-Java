package Etapa1;

import java.util.Scanner;
public class C07EXTRA2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double quantidade,total, precoKg = 0, preco,
                desconto = 0, totalFinal;
        String tipoCarne = "", resposta;
        boolean cartaoTabajara;
        System.out.println("Escolha o tipo de carne:");
        System.out.println("1 - Filé Duplo");
        System.out.println("2 - Alcatra");
        System.out.println("3 - Picanha");
        int tipo = teclado.nextInt();

        // Quantidade
        System.out.print("Digite a quantidade (em Kg): ");
        quantidade = teclado.nextDouble();

        teclado.nextLine();

        // Pagamento com cartão?
        System.out.print("Pagamento com cartão Tabajara? (sim/nao): ");
        resposta = teclado.nextLine();
        cartaoTabajara = resposta.equalsIgnoreCase("sim");

        // Definir tipo e preço por kg
        switch (tipo) {
            case 1:
                tipoCarne = "Filé Duplo";
                precoKg = (quantidade <= 5) ? 4.90 : 5.80;
                break;
            case 2:
                tipoCarne = "Alcatra";
                precoKg = (quantidade <= 5) ? 5.90 : 6.80;
                break;
            case 3:
                tipoCarne = "Picanha";
                precoKg = (quantidade <= 5) ? 6.90 : 7.80;
                break;
            default:
                System.out.println("Tipo de carne inválido.");
        }

        // Cálculo total
        total = quantidade * precoKg;

        // Verifica desconto
        if (cartaoTabajara) {
            desconto = total * 0.05;
        }

        totalFinal = total - desconto;

        // Exibir cupom fiscal
        System.out.println("\n--- CUPOM FISCAL ---");
        System.out.println("Tipo de carne: " +tipoCarne);
        System.out.println("Quantidade: " + quantidade + " Kg");
        System.out.printf("Preço total: R$ %.2f\n", total);
        System.out.println("Tipo de pagamento: " + (cartaoTabajara ? "Cartão Tabajara" : "Outro"));
        System.out.printf("Valor do desconto: R$ %.2f\n", desconto);
        System.out.printf("Valor a pagar: R$ %.2f\n", totalFinal);

        teclado.close();

    }
}
