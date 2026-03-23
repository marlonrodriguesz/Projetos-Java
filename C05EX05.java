package Etapa1;

//Autor: Marlon Daniel da Costa Rodrigues

import java.util.Scanner;
public class C05EX05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        double kelvin, fahrenheit, celsius;
        System.out.print("Informe o valor de Celsius: ");
        celsius = teclado.nextDouble();
        kelvin = celsius + 273;
        fahrenheit = (celsius * 9 + 160) /5;
        System.out.println("Fahrenheit: "+fahrenheit);
        System.out.println("Kelvin: "+kelvin);
        teclado.close();
    }
}
