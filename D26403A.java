//Autor: Marlon Daniel da Costa Rodrigues
package Etapa2;
import java.util.Scanner;

public class D26403A {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double area;
        int B, b;

        System.out.print("Informe o valor de B: ");
        B = teclado.nextInt();
        System.out.print("Informe o valor de b: ");
        b = teclado.nextInt();
        for (int h = 10; h <= 50; h += 2) {
            area = ((B + b) * h) / 2.0;
            System.out.println(area);
        }
        teclado.close();
    }
}
