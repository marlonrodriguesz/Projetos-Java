//Autor: Marlon Daniel da Costa Rodrigues
package Etapa2;

import java.util.Scanner;

public class D26403C {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String placa, sexo, placaMaior = "";
        double fipe, premio, somaPremios = 0, percentual, premioMaior = 0,
                premioFinal;
        int qtdSinistros, idadeCondutor, contCalculados = 0;

        do {
            System.out.print("Informe a placa do veículo: ");
            placa = teclado.nextLine();
            if (placa.equalsIgnoreCase("X")) {
                break;
            }

            System.out.print("Informe a FIPE do veículo: ");
            fipe = teclado.nextDouble();
            premio = fipe * 2.5;


            System.out.print("Informe a quantidade de sinistros: ");
            qtdSinistros = teclado.nextInt();
            if (qtdSinistros > 1 && qtdSinistros <= 3) {
                percentual = premio + 0.10;
            } else {
                percentual = premio + 0.15;
            }

            System.out.print("Informe o sexo do condutor principal " +
                    "use 'M' para masculino e 'F' para feminino: ");
            sexo = teclado.nextLine();
            teclado.nextLine();

            System.out.print("Informe a idade do condutor: ");
            idadeCondutor = teclado.nextInt();
            teclado.nextLine();


            if (sexo.equalsIgnoreCase("F")) {
                premioFinal = premio + percentual - (fipe * 0.5) - (idadeCondutor * 10);
                somaPremios += premioFinal;
                System.out.println("Prêmio: " + premioFinal);

            }

            // Quantidade de prêmios calculados se for homem
            if (sexo.equalsIgnoreCase("M")) {
                premioFinal = premio + percentual - (idadeCondutor * 10);
                somaPremios += premioFinal;
                contCalculados++;
                System.out.println("Prêmio: " + premioFinal);
                if (premioFinal > premioMaior) {
                    premioMaior = premioFinal;
                    placaMaior = placa;
                }
            }


        } while (true);
        System.out.println("Montante total dos prêmios calculados: " + somaPremios);
        System.out.println("Quantidade solicitada: " + contCalculados);
        System.out.println("Placa do veículo de maior prêmio: " + placaMaior);
        teclado.close();
    }
}
