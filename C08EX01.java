package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C08EX01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        //Faça um programa para calcular e imprimir a área de 10 círculos,
        //cujos raios serão informados pelo usuário. Use o valor de     igual a 3.1416.
        double area, raio;
        final double pi = 3.1416;

        for(int i =1; i <= 10; i++){
            System.out.print("Informe o valor do raio: ");
            raio = teclado.nextDouble();
            area = pi * (Math.pow(raio,2));
            System.out.printf("Área: %1.2f \n",area);
        }
        teclado.close();
    }
}
