package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double distancia, X1, X2, y1, y2;
        System.out.print("Informe a coordenada do ponto x1: ");
        X1 = teclado.nextDouble();
        System.out.print("Informe a coordenada do ponto y1: ");
        y1 = teclado.nextDouble();
        System.out.print("Informe a coordenada do ponto x2: ");
        X2 = teclado.nextDouble();
        System.out.print("Informe a coordenada do ponto y2: ");
        y2 = teclado.nextDouble();
        distancia = Math.sqrt(Math.pow(X1 - X2, 2) + Math.pow(y1 -y2, 2));
        System.out.println("Distância = "+distancia);
        teclado.close();
    }
}
