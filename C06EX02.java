package Etapa1;

import java.util.Scanner;
public class C06EX02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
            double poluentes, multa;
            System.out.print("Informe a quantidade de poluentes emitidos: ");
            poluentes = teclado.nextDouble();

        if (poluentes <= 1500)
            multa = 0;

        else
            if (poluentes <=3000)
                  multa = 3000;

            else
                multa = 5.0000 * poluentes;

                System.out.println("R$ "+multa);
                teclado.close();
    }
}
