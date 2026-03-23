package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX09 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double altura, pesoIdeal;
        char sexo;
        System.out.print("Informe sua altura (em metros): ");
        altura = teclado.nextDouble();

        System.out.print("Informe seu sexo (F)para feminino, (M) para masculino: ");
        sexo = teclado.next().toUpperCase().charAt(0);


        if (sexo == 'M') {
            pesoIdeal = (72.7 * altura)-58;
            System.out.printf("Seu peso ideal é: %.2f kg%n", pesoIdeal);
        }
        else if (sexo == 'F') {
            pesoIdeal = (62.1 * altura)-44.7;
            System.out.printf("Seu peso ideal é: %.2f kg%n", pesoIdeal);
        }
        else {
            System.out.println("Sexo inválido, use F ou M.");
        }
        teclado.close();
    }
}
