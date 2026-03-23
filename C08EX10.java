package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int quantidade, somaQuanti = 0;
        double preco, custoParcial, custoTotal = 0, custoMaior = 0;
        String insumo, insumoMaior = "";

        System.out.print("Informe o número de insumos: ");
        int insumos = teclado.nextInt();
        teclado.nextLine();
        for(int i = 1; i <= insumos;i++){
            teclado.nextLine();
            System.out.print("Informe o insumo: ");
            insumo = teclado.nextLine();
            System.out.print("Informe a quantidade: ");
            quantidade = teclado.nextInt();
            System.out.print("Informeo o preço do produto: ");
            preco = teclado.nextDouble();


            custoParcial = quantidade * preco;
            custoTotal += custoParcial;

            if(custoParcial > custoMaior){
                custoMaior = custoParcial;
                insumoMaior = insumo;
            }
        }
        double mediaCustos = custoTotal/insumos;
        System.out.println("\n ------ RESULTADOS ------");
        System.out.printf("\nCusto Total R$ %.2f",custoTotal);
        System.out.printf("\nMédia dos custos Parciais R$ %.2f",mediaCustos);
        System.out.println("\nNome do insumo maior: "+insumoMaior);
        teclado.close();
    }
}
