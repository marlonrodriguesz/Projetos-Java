package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import javax.swing.*;
import java.util.Scanner;

public class C08EX12 {
    public static void main(String[] args) {
        double preco, faturamento = 0;
        String[] botoesOp = {"1", "2", "3", "4", "5"};

        for (int i = 1; i <= 100; i++) {

            int cod = JOptionPane.showOptionDialog(null,
                    "Informe o codigo do produto",
                    "aula de java", 0,
                    JOptionPane.QUESTION_MESSAGE,
                    null, botoesOp, "1");


            switch (cod) {
                case 0: // Código 1
                    faturamento += 1565.00;
                    break;
                case 1: // Código 2
                    faturamento += 1890.00;
                    break;
                case 2: // Código 3
                    faturamento += 2150.00;
                    break;
                case 3: // Código 4
                    faturamento += 2963.00;
                    break;
                case 4: // Código 5
                    faturamento += 3750.00;
                    break;
                default:
            }
            System.out.printf("Faturamento total do período: R$ %.2f ", faturamento);
        }
    }
}