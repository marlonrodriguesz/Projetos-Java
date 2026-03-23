package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double altura, peso, IMC;
        String nome;
        System.out.print("Informe seu nome: ");
        nome = teclado.nextLine();
        System.out.print("Informe sua altura: ");
        altura = teclado.nextDouble();
        System.out.print("Informe seu peso em (KG): ");
        peso = teclado.nextDouble();

        IMC = peso/(Math.pow(altura,2));
        if (IMC < 18) {
        System.out.println("Pessoa está obesa: ");
        }
        else if (IMC >18.5 && IMC <=19.9) {
            System.out.println("Pessoa está abaixo do peso: ");
        }
        else if (IMC >=20 && IMC <=25) {
            System.out.println("Pessoa está no peso ideal");
        }
        else if (IMC >=27) {
            System.out.println("Pessoa está obesa");
        }
        System.out.println("Nome: "+nome);
        System.out.println("Imc: "+IMC);
        teclado.close();
    }
}
