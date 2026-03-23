package Etapa2;

//Autor: Marlon Daniel da Costa Rodrigues

public class C09EX09 {
    public static void main(String[] args) {
        double serie = 0, den, num;

        for (int aux = 0; aux <= 30; aux++){
           num = Math.pow(3, aux + 2);
           den = (10 + aux) * Math.sqrt(Math.pow(aux + 1, 4));
           serie += num / den;
        }
        serie = 100 - Math.pow(serie,3);
        System.out.println(serie);
    }
}
