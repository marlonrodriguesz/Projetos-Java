package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        int numeros, soma = 0, contImpar = 0;

        for (int i = 1; i <= 10; i++){
            System.out.print("Informe 10 números inteiros: ");
            numeros = teclado.nextInt();
            if (numeros % 4 == 0) {
                soma+= numeros;
            }
            if (numeros % 3 == 0){
                contImpar++;
            }
        }
        System.out.println("Soma dos números divisíveis por 4: "+soma);
        System.out.println("Quantidade de números divisíveis por 3: "+contImpar);
    }
}