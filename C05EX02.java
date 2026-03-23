package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX02 {
    public static void main(String[] args) {
        double raio, area, volume;
        Scanner teclado = new Scanner(System.in);
        System.out.print("Informe o valor do Raio: ");
        raio = teclado.nextDouble();
        area = 4 * 3.1416 * Math.pow(raio,2);
        volume = (4/3.0) * 3.1416 * Math.pow(raio,3);
        System.out.println("Informe a area: "+area);
        System.out.println("Informe o volume: + "+volume);
        teclado.close();
    }
}
