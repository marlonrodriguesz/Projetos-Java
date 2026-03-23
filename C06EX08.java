package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        String nome;
        double peso,pesominimo, pesomax, altura, imc;
        System.out.print("Informe seu nome: ");
        nome = teclado.next();
        System.out.print("Informe sua altura: ");
        altura = teclado.nextDouble();
        System.out.print("Informe seu peso atual em (KG): ");
        peso = teclado.nextDouble();

        pesominimo = 20 * Math.pow(altura,2);
        pesomax = 25 * Math.pow(altura,2);

        imc = peso/ (Math.pow(altura,2));
        if (peso < pesominimo){
            System.out.println("Pessoa está abaixo do peso");
        }
        else if (peso > pesomax) {
            System.out.println("Pessoa está no peso ideal");
        }
        else {
            System.out.println("Pessoa está acima do peso");
        }
        teclado.close();

        System.out.printf("Sua faixa de peso ideal é entre %.2f kg e %.2f kg.\n", pesominimo, pesomax);
    }
}
