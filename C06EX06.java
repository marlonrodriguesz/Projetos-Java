package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C06EX06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double  a, b, c,x, fx, x1, x2, delta;
        System.out.print("Informe o valor de A: ");
        a = teclado.nextDouble();
        System.out.print("Informe o valor de B: ");
        b = teclado.nextDouble();
        System.out.print("Informe o valor de C: ");
        c = teclado.nextDouble();


        delta = Math.pow(b,2) - 4 * (a * c);

        if (delta > 0 ){
            x1 = (- b + Math.sqrt(delta)) / (2 * a);
            x2 = (- b - Math.sqrt(delta)) / (2 * a);
            System.out.println("A equação tem 2 raízes reais: "+x1 + " e "+ x2);
        }
        else if (delta == 0){
            x1 =  - b / (2 * a);
            System.out.println("A equação tem 1 raíz = "+x1);
        }
        else {
            System.out.println("A equação não tem raízes");
        }
        teclado.close();
        }
}
