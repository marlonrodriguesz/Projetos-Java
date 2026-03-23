//Autor: Marlon Daniel da Costa Rodrigues
package Etapa2;

public class D26403B {
    public static void main(String[] args) {
        double serie = 0, num, den = 5;
        for (int aux = 1; aux <= 50; aux++) {
            num = Math.pow(5, aux + 1) + Math.pow(3, aux);
            den += 100;
            serie += num / den;
        }
        serie = Math.cbrt(serie) - 100;
        System.out.println(serie);
    }
}
